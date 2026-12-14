package defpackage;

/* JADX INFO: renamed from: az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2969az implements InterfaceC7379rS {
    public final /* synthetic */ int a;
    public final /* synthetic */ C5109iz b;

    public /* synthetic */ C2969az(C5109iz c5109iz, int i) {
        this.a = i;
        this.b = c5109iz;
    }

    @Override // defpackage.InterfaceC7379rS
    public final void a(Object obj) {
        AbstractC7354rL2 abstractC7354rL2 = (AbstractC7354rL2) obj;
        switch (this.a) {
            case 0:
                if (abstractC7354rL2 instanceof C6819pL2) {
                    C6819pL2 c6819pL2 = (C6819pL2) abstractC7354rL2;
                    boolean z = c6819pL2.c != 0;
                    C5109iz c5109iz = this.b;
                    if (!z) {
                        c5109iz.e = c6819pL2.b.a.toString();
                    } else {
                        c5109iz.f = true;
                    }
                }
                break;
            default:
                if (abstractC7354rL2 instanceof C6819pL2) {
                    C6819pL2 c6819pL3 = (C6819pL2) abstractC7354rL2;
                    boolean z2 = c6819pL3.c != 0;
                    C5109iz c5109iz2 = this.b;
                    if (!z2) {
                        c5109iz2.m = c6819pL3.b.a.toString();
                    } else {
                        c5109iz2.n = true;
                    }
                }
                break;
        }
    }
}
