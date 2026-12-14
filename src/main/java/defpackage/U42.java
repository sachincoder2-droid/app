package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum U42 {
    ALERT(-0.15f, "Alert"),
    BALANCED(0.0f, "Balanced"),
    RESERVED(0.15f, "Reserved");

    private final String label;
    private final float offset;
    private static final /* synthetic */ InterfaceC5686l70 $ENTRIES = new C5954m70(values());
    public static final T42 Companion = new T42();

    U42(float f, String str) {
        this.offset = f;
        this.label = str;
    }

    public static InterfaceC5686l70 getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getOffset() {
        return this.offset;
    }
}
