package ru.ivanov.NauJava.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import ru.ivanov.NauJava.entity.Contact;
import ru.ivanov.NauJava.repository.ContactRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ContactServiceImplTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactServiceImpl contactService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addContact_shouldSaveContact() {
        // arrange
        doAnswer(invocation -> {
            Contact c = invocation.getArgument(0);
            c.setId(42L); // simulate DB generated id
            return c;
        }).when(contactRepository).save(any(Contact.class));

        // act
        contactService.addContact("Ivan", "Petrov", "Developer");

        // assert
        ArgumentCaptor<Contact> captor = ArgumentCaptor.forClass(Contact.class);
        verify(contactRepository, times(1)).save(captor.capture());
        Contact saved = captor.getValue();
        assertEquals("Ivan", saved.getFirstName());
        assertEquals("Petrov", saved.getLastName());
        assertEquals("Developer", saved.getPosition());
    }

    @Test
    void findById_whenExists_shouldReturnContact() {
        Contact c = new Contact("John", "Doe", "Manager");
        c.setId(10L);
        when(contactRepository.findById(10L)).thenReturn(Optional.of(c));

        Contact result = contactService.findById(10L);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals("John", result.getFirstName());
    }

    @Test
    void findById_whenNotExists_shouldReturnNull() {
        when(contactRepository.findById(99L)).thenReturn(Optional.empty());
        Contact result = contactService.findById(99L);
        assertNull(result);
    }

    @Test
    void updateContact_whenExists_shouldModifyAndSave() {
        Contact existing = new Contact("A", "B", "Old");
        existing.setId(5L);
        when(contactRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(contactRepository.save(any(Contact.class))).thenAnswer(i -> i.getArgument(0));

        contactService.updateContact(5L, "First", "Last", "NewPos");

        verify(contactRepository, times(1)).save(existing);
        assertEquals("First", existing.getFirstName());
        assertEquals("Last", existing.getLastName());
        assertEquals("NewPos", existing.getPosition());
    }

    @Test
    void updateContact_whenNotExists_shouldDoNothing() {
        when(contactRepository.findById(100L)).thenReturn(Optional.empty());
        contactService.updateContact(100L, "X", "Y", "Z");
        verify(contactRepository, never()).save(any());
    }

    @Test
    void deleteById_shouldCallRepository() {
        doNothing().when(contactRepository).deleteById(7L);
        contactService.deleteById(7L);
        verify(contactRepository, times(1)).deleteById(7L);
    }
}
