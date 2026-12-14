package defpackage;

/* JADX INFO: renamed from: qn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7207qn1 {
    public static final C6939pn1 a;
    public static final C6939pn1 b;

    static {
        C6939pn1 c6939pn1 = null;
        try {
            c6939pn1 = (C6939pn1) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c6939pn1;
        b = new C6939pn1();
    }
}
