package Register;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class DogRegisterTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;

    @AfterEach
    void restoreConsole() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    @Test
    void giveDogCommandGivesTheDogToTheOwner() {
        String output = runProgramWith("add dogs and owners", "give dog", "Emma", "Henrik", "exit");

        assertTrue(output.contains("Henrik now owns"), output);
    }

    @Test
    void menuOptionSixGivesTheDogToTheOwner() {
        String output = runProgramWith("0", "6", "Emma", "Henrik", "exit");

        assertTrue(output.contains("Henrik now owns"), output);
    }

    @Test
    void aDogThatAlreadyHasAnOwnerCannotBeGivenAway() {
        String output = runProgramWith("0", "6", "Emma", "Henrik", "6", "Emma", "exit");

        assertTrue(output.contains("Error: the dog already has an owner"), output);
    }

    /** Types the commands into the program, one per line, and returns everything it printed. */
    private String runProgramWith(String... commands) {
        System.setIn(new ByteArrayInputStream((String.join("\n", commands) + "\n").getBytes()));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        new DogRegister().executeMainLoop();

        return output.toString();
    }
}
