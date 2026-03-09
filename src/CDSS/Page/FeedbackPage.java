package CDSS.Page;

import CDSS.Core.ClinicalGuideline;
import CDSS.Utils.InputValidator;
import CDSS.Utils.TextSplitter;

import java.util.List;

/**
 * The FeedbackPage class provides functionality for healthcare professionals to give feedback
 * on clinical guidelines. This helps in improving the quality and relevance of the guidelines
 * used in the Clinical Decision Support System (CDSS).
 */
public class FeedbackPage {

    /**
     * Displays a feedback mechanism where users can select a clinical guideline and provide feedback.
     *
     * @param clinicalGuidelines List of available clinical guidelines for feedback.
     */
    public static void createFeedbackMechanism(List<ClinicalGuideline> clinicalGuidelines) {
        while (true) {
            ClinicalGuideline matchClinicalGuideline;

            displayGuidelineList(clinicalGuidelines);  // Display all available clinical guidelines

            // Prompt user to select a clinical guideline for feedback or enter 0 to go back
            String selectedClinicalID = InputValidator.getValidStringInput(
                    "Please enter the clinical guideline ID you would like to give feedback for (or enter 0 to go back): ");

            // Check if the selected guideline exists
            matchClinicalGuideline = SharedMethod.findGuidelineById(clinicalGuidelines, selectedClinicalID);

            if (matchClinicalGuideline != null) {
                // If a valid guideline is selected, prompt for feedback
                String feedback = InputValidator.getValidStringWithSpaceInput(
                        "Enter your feedback for this guideline: ");

                // Save the feedback to a file
                matchClinicalGuideline.saveFeedbackToFile(feedback);

                System.out.println("✅ Thank you for your feedback! It has been successfully recorded.");
                break;  // Exit feedback loop after successful submission
            }

            if (selectedClinicalID.equals("0")) {
                break;  // Exit feedback mechanism and return to the previous menu
            } else {
                System.out.print("❌ Invalid input, please try again.\n");
            }
        }
    }

    /**
     * Displays the list of clinical guidelines along with their descriptions and supporting evidence.
     *
     * @param clinicalGuidelines List of clinical guidelines to display.
     */
    public static void displayGuidelineList(List<ClinicalGuideline> clinicalGuidelines) {
        // Adjusted header with fine-tuned column widths for proper alignment
        System.out.printf("%-6s %-15s %-40s %-70s %-15s %-35s %-60s %-12s %-10s %-70s %n",
                "ID",
                "Type",
                "Description",
                "Supporting Evidence",
                "BP Threshold",
                "Authoring Committee",
                "Reference Document",
                "Updated",
                "Priority",
                "Follow-up Recommendation");

        // Line separator for better visual distinction
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        // Iterate and print each guideline
        for (ClinicalGuideline guideline : clinicalGuidelines) {
            // Split long text for Supporting Evidence and Follow-up Recommendation
            List<String> evidenceLines = TextSplitter.splitText(guideline.getSupportingEvidence(), 50);
            List<String> followUpLines = TextSplitter.splitText(guideline.getFollowUpRecommendation(), 50);

            // Determine the maximum number of lines needed
            int maxLines = Math.max(evidenceLines.size(), followUpLines.size());

            // Print each line, aligning columns properly
            for (int i = 0; i < maxLines; i++) {
                System.out.printf("%-6s %-15s %-40s %-70s %-15s %-35s %-60s %-12s %-10s %-70s %n",
                        i == 0 ? guideline.getGuidelineId() : "",       // Only print on first line
                        i == 0 ? guideline.getGuideLineType() : "",
                        i == 0 ? guideline.getGuideDescription() : "",
                        i < evidenceLines.size() ? evidenceLines.get(i) : "",
                        i == 0 ? guideline.getBloodPressureSystolicThreshHold() : "",
                        i == 0 ? guideline.getAuthoringCommittee() : "",
                        i == 0 ? guideline.getReferenceDocuments() : "",
                        i == 0 ? guideline.getLastUpdated() : "",
                        i == 0 ? guideline.getPriorityLevel() : "",
                        i < followUpLines.size() ? followUpLines.get(i) : "");
            }

            // Add a blank line between entries for readability
            System.out.println();
        }
    }

}
