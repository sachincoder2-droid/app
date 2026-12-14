package defpackage;

/* JADX INFO: renamed from: Cu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0290Cu implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2628Zg2 P;

    public /* synthetic */ C0290Cu(C2628Zg2 c2628Zg2, int i) {
        this.O = i;
        this.P = c2628Zg2;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        switch (this.O) {
            case 0:
                InterfaceC5173jC0 interfaceC5173jC0 = (InterfaceC5173jC0) obj;
                boolean z = interfaceC5173jC0 instanceof C7493rs0;
                C2628Zg2 c2628Zg2 = this.P;
                if (z) {
                    c2628Zg2.add(interfaceC5173jC0);
                } else if (interfaceC5173jC0 instanceof C7761ss0) {
                    c2628Zg2.remove(((C7761ss0) interfaceC5173jC0).a);
                } else if (interfaceC5173jC0 instanceof C7170qf0) {
                    c2628Zg2.add(interfaceC5173jC0);
                } else if (interfaceC5173jC0 instanceof C7437rf0) {
                    c2628Zg2.remove(((C7437rf0) interfaceC5173jC0).a);
                } else if (interfaceC5173jC0 instanceof BK1) {
                    c2628Zg2.add(interfaceC5173jC0);
                } else if (interfaceC5173jC0 instanceof CK1) {
                    c2628Zg2.remove(((CK1) interfaceC5173jC0).a);
                } else if (interfaceC5173jC0 instanceof AK1) {
                    c2628Zg2.remove(((AK1) interfaceC5173jC0).a);
                }
                break;
            case 1:
                InterfaceC5173jC0 interfaceC5173jC1 = (InterfaceC5173jC0) obj;
                boolean z2 = interfaceC5173jC1 instanceof C7493rs0;
                C2628Zg2 c2628Zg3 = this.P;
                if (z2) {
                    c2628Zg3.add(interfaceC5173jC1);
                } else if (interfaceC5173jC1 instanceof C7761ss0) {
                    c2628Zg3.remove(((C7761ss0) interfaceC5173jC1).a);
                } else if (interfaceC5173jC1 instanceof C7170qf0) {
                    c2628Zg3.add(interfaceC5173jC1);
                } else if (interfaceC5173jC1 instanceof C7437rf0) {
                    c2628Zg3.remove(((C7437rf0) interfaceC5173jC1).a);
                } else if (interfaceC5173jC1 instanceof BK1) {
                    c2628Zg3.add(interfaceC5173jC1);
                } else if (interfaceC5173jC1 instanceof CK1) {
                    c2628Zg3.remove(((CK1) interfaceC5173jC1).a);
                } else if (interfaceC5173jC1 instanceof AK1) {
                    c2628Zg3.remove(((AK1) interfaceC5173jC1).a);
                } else if (interfaceC5173jC1 instanceof J20) {
                    c2628Zg3.add(interfaceC5173jC1);
                } else if (interfaceC5173jC1 instanceof K20) {
                    c2628Zg3.remove(((K20) interfaceC5173jC1).a);
                } else if (interfaceC5173jC1 instanceof I20) {
                    c2628Zg3.remove(((I20) interfaceC5173jC1).a);
                }
                break;
            default:
                InterfaceC5173jC0 interfaceC5173jC2 = (InterfaceC5173jC0) obj;
                boolean z3 = interfaceC5173jC2 instanceof BK1;
                C2628Zg2 c2628Zg4 = this.P;
                if (z3) {
                    c2628Zg4.add(interfaceC5173jC2);
                } else if (interfaceC5173jC2 instanceof CK1) {
                    c2628Zg4.remove(((CK1) interfaceC5173jC2).a);
                } else if (interfaceC5173jC2 instanceof AK1) {
                    c2628Zg4.remove(((AK1) interfaceC5173jC2).a);
                } else if (interfaceC5173jC2 instanceof J20) {
                    c2628Zg4.add(interfaceC5173jC2);
                } else if (interfaceC5173jC2 instanceof K20) {
                    c2628Zg4.remove(((K20) interfaceC5173jC2).a);
                } else if (interfaceC5173jC2 instanceof I20) {
                    c2628Zg4.remove(((I20) interfaceC5173jC2).a);
                }
                break;
        }
        return UG2.a;
    }
}
