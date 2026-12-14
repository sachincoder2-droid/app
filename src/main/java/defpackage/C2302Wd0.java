package defpackage;

/* JADX INFO: renamed from: Wd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2302Wd0 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2302Wd0(String str) {
        super(str);
        Je3.f(str, "Detail message must not be empty");
    }
}
