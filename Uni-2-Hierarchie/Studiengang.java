public enum Studiengang {
    CS_BA("Bachelor Informatik"),
    CS_MA("Master Informatik"),
    CE_BA("Bachelor Computer Engineering"),
    CE_MA("Master Computer Engineering"),
    WI_BA("Bachelor Wirtschaftsinformatik"),
    WI_MA("Master Wirtschaftsinformatik");

    private final String displayName;

    Studiengang(String displayName) {this.displayName = displayName;}

    public String toString() {return displayName;}
}
