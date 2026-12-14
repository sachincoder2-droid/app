package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface KE2 {
    Object a();

    default boolean b(Object obj, Object obj2) {
        return obj.equals(a()) && obj2.equals(c());
    }

    Object c();
}
