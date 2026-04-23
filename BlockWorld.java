public class stackPlanning {

    public static void main(String[] args) {

        System.out.println("=== HASIL PLANNING (Goal Stack Planning) ===\n");

        // langkah-langkah planning
        String[] planning = {
            "1. unstack(B, F)",
            "2. stack(B, D)",
            "3. unstack(A, C)",
            "4. stack(A, I)"
        };

        // menampilkan hasil
        for (String step : planning) {
            System.out.println(step);
        }

        System.out.println("\n=== Planning Selesai ===");
    }
}