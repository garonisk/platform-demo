package com.garonisk.platformdemo.note;

import com.garonisk.platformdemo.TestcontainersConfiguration;
import com.garonisk.platformdemo.model.Note;
import com.garonisk.platformdemo.repository.NoteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
class NoteRepositoryTest {

    @Autowired
    private NoteRepository repository;

    @Test
    void savesNoteAndSetsGeneratedFields() {
        Note saved = repository.save(new Note("Title", "Content"));

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
    }

    @Test
    void findsSavedNote() {
        Note saved = repository.save(new Note("Find me", "Some text"));

        assertThat(repository.findById(saved.getId()))
                .isPresent()
                .get()
                .extracting(Note::getTitle)
                .isEqualTo("Find me");
    }
}
