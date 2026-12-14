package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class NU0 {
    public static final MU0 a;
    public static final MU0 b;

    static {
        MU0 mu0 = null;
        try {
            mu0 = (MU0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = mu0;
        b = new MU0();
    }
}
