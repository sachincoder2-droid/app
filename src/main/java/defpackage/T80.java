package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class T80 {
    public static final S80 a = new S80();
    public static final S80 b;

    static {
        S80 s80 = null;
        try {
            s80 = (S80) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = s80;
    }
}
