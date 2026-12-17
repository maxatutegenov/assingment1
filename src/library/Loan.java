package library;

public class Loan {
    private int loanId;
    private int daysBorrowed;
    private double finePerDay;
    private boolean returned;

    public Loan() {
        this(0, 0, 0.50, false);
    }

    public Loan(int loanId, int daysBorrowed, double finePerDay, boolean returned) {
        setLoanId(loanId);
        setDaysBorrowed(daysBorrowed);
        setFinePerDay(finePerDay);
        this.returned = returned;
    }

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        if (loanId >= 0) {
            this.loanId = loanId;
        }
    }

    public int getDaysBorrowed() {
        return daysBorrowed;
    }

    public void setDaysBorrowed(int daysBorrowed) {
        if (daysBorrowed >= 0) {
            this.daysBorrowed = daysBorrowed;
        }
    }

    public double getFinePerDay() {
        return finePerDay;
    }

    public void setFinePerDay(double finePerDay) {
        if (finePerDay >= 0) {
            this.finePerDay = finePerDay;
        }
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    // A fine is charged only for days beyond the 14-day loan period.
    public double calculateFine() {
        if (returned || daysBorrowed <= 14) {
            return 0.0;
        }
        return (daysBorrowed - 14) * finePerDay;
    }

    // Changes the loan state to show that the book has been returned.
    public void markReturned() {
        returned = true;
        System.out.println("Loan " + loanId + " has been marked as returned.");
    }

    // Extends the loan period by a positive number of days.
    public void extendLoan(int extraDays) {
        if (!returned && extraDays > 0) {
            daysBorrowed += extraDays;
            System.out.println("Loan " + loanId + " extended by " + extraDays + " day(s).");
        } else {
            System.out.println("Loan cannot be extended. Check its status and the number of days.");
        }
    }

    public String getLoanInfo() {
        return "Loan ID: " + loanId + ", Days borrowed: " + daysBorrowed
                + ", Fine per day: $" + String.format("%.2f", finePerDay)
                + ", Returned: " + returned;
    }
}
