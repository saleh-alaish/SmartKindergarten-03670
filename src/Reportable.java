/**
 * Contract for any part of the system that can produce a report.
 * It is implemented by unrelated classes, such as Director and Classroom.
 *
 * @author Saleh
 * @version 2.0
 */
public interface Reportable {

    /**
     * Builds a short report as text.
     *
     * @return the report text
     */
    public String generateReport();
}
