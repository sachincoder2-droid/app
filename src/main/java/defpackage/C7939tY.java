package defpackage;

/* JADX INFO: renamed from: tY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7939tY implements InterfaceC9499zM {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C7939tY(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC9499zM
    public final long a() {
        switch (this.a) {
            case 0:
                C8475vY c8475vY = (C8475vY) this.b;
                long jA = c8475vY.g0.a();
                if (jA != 16) {
                    return jA;
                }
                YV1 yv1 = (YV1) AbstractC3974ei3.a(c8475vY, AbstractC3649dW1.b);
                if (yv1 != null) {
                    long j = yv1.a;
                    if (j != 16) {
                        return j;
                    }
                }
                return ((C8427vM) AbstractC3974ei3.a(c8475vY, RS.a)).a;
            default:
                return ((C4720hW1) this.b).c;
        }
    }
}
