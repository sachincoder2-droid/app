package defpackage;

/* JADX INFO: renamed from: qe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7165qe0 extends InterfaceC9302yd {
    @Override // defpackage.InterfaceC9302yd
    default InterfaceC4137fK2 a(UF2 uf2) {
        return new C6956pr2(this);
    }

    long b(float f, float f2, float f3);

    float c(float f, float f2, float f3, long j);

    float d(float f, float f2, float f3, long j);

    default float e(float f, float f2, float f3) {
        return d(f, f2, f3, b(f, f2, f3));
    }
}
