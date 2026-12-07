package cricket;

// Generic class with two type parameters, as covered in Module 5.
public class MatchRecord<T, U> {
    private T matchNumber;
    private U result;

    public MatchRecord(T matchNumber, U result) {
        this.matchNumber = matchNumber;
        this.result = result;
    }

    public T getMatchNumber() {
        return matchNumber;
    }

    public U getResult() {
        return result;
    }

    public void display() {
        System.out.println("Generic match record: Match "
                + matchNumber + ", Result: " + result);
    }
}
