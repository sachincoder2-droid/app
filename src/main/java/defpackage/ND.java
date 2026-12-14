package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ND {
    public static final C7191qj1 O;
    public static final ND P;
    public static final /* synthetic */ ND[] Q;
    public static final /* synthetic */ C5954m70 R;

    /* JADX INFO: Fake field, exist only in values array */
    ND EF0;

    static {
        ND nd = new ND("UNASSIGNED", 0);
        ND nd2 = new ND("UPPERCASE_LETTER", 1);
        ND nd3 = new ND("LOWERCASE_LETTER", 2);
        ND nd4 = new ND("TITLECASE_LETTER", 3);
        ND nd5 = new ND("MODIFIER_LETTER", 4);
        ND nd6 = new ND("OTHER_LETTER", 5);
        ND nd7 = new ND("NON_SPACING_MARK", 6);
        ND nd8 = new ND("ENCLOSING_MARK", 7);
        ND nd9 = new ND("COMBINING_SPACING_MARK", 8);
        ND nd10 = new ND("DECIMAL_DIGIT_NUMBER", 9);
        ND nd11 = new ND("LETTER_NUMBER", 10);
        ND nd12 = new ND("OTHER_NUMBER", 11);
        ND nd13 = new ND("SPACE_SEPARATOR", 12);
        ND nd14 = new ND("LINE_SEPARATOR", 13);
        ND nd15 = new ND("PARAGRAPH_SEPARATOR", 14);
        ND nd16 = new ND("CONTROL", 15);
        ND nd17 = new ND("FORMAT", 16);
        P = nd17;
        ND[] ndArr = {nd, nd2, nd3, nd4, nd5, nd6, nd7, nd8, nd9, nd10, nd11, nd12, nd13, nd14, nd15, nd16, nd17, new ND("PRIVATE_USE", 17), new ND("SURROGATE", 18), new ND("DASH_PUNCTUATION", 19), new ND("START_PUNCTUATION", 20), new ND("END_PUNCTUATION", 21), new ND("CONNECTOR_PUNCTUATION", 22), new ND("OTHER_PUNCTUATION", 23), new ND("MATH_SYMBOL", 24), new ND("CURRENCY_SYMBOL", 25), new ND("MODIFIER_SYMBOL", 26), new ND("OTHER_SYMBOL", 27), new ND("INITIAL_QUOTE_PUNCTUATION", 28), new ND("FINAL_QUOTE_PUNCTUATION", 29)};
        Q = ndArr;
        R = new C5954m70(ndArr);
        O = new C7191qj1(22);
    }

    public static ND valueOf(String str) {
        return (ND) Enum.valueOf(ND.class, str);
    }

    public static ND[] values() {
        return (ND[]) Q.clone();
    }
}
