package defpackage;

/* JADX INFO: renamed from: dM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3610dM2 {
    default AbstractC2807aM2 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default AbstractC2807aM2 b(Class cls, C1184Lj1 c1184Lj1) {
        return a(cls);
    }

    default AbstractC2807aM2 c(C7335rH c7335rH, C1184Lj1 c1184Lj1) {
        return b(c7335rH.a(), c1184Lj1);
    }
}
