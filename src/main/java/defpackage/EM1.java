package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class EM1 implements QJ2 {
    public final /* synthetic */ int a;
    public boolean b = false;
    public boolean c = false;
    public C8494vc0 d;
    public final InterfaceC8822wp1 e;

    public /* synthetic */ EM1(InterfaceC8822wp1 interfaceC8822wp1, int i) {
        this.a = i;
        this.e = interfaceC8822wp1;
    }

    @Override // defpackage.QJ2
    public final QJ2 b(String str) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    throw new C60("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((CM1) this.e).c(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new C60("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((WZ2) this.e).b(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new C60("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((Q43) this.e).b(this.d, str, this.c);
                return this;
        }
    }

    @Override // defpackage.QJ2
    public final QJ2 c(boolean z) {
        switch (this.a) {
            case 0:
                if (this.b) {
                    throw new C60("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((CM1) this.e).b(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new C60("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((WZ2) this.e).c(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new C60("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((Q43) this.e).c(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
