package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: sf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7705sf0 implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    public /* synthetic */ C7705sf0(ArrayList arrayList, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        this.O = i;
        this.P = arrayList;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        switch (this.O) {
            case 0:
                InterfaceC5173jC0 interfaceC5173jC0 = (InterfaceC5173jC0) obj;
                boolean z = interfaceC5173jC0 instanceof C7170qf0;
                List list = this.P;
                if (z) {
                    list.add(interfaceC5173jC0);
                } else if (interfaceC5173jC0 instanceof C7437rf0) {
                    list.remove(((C7437rf0) interfaceC5173jC0).a);
                }
                this.Q.setValue(Boolean.valueOf(!list.isEmpty()));
                break;
            default:
                InterfaceC5173jC0 interfaceC5173jC1 = (InterfaceC5173jC0) obj;
                boolean z2 = interfaceC5173jC1 instanceof BK1;
                List list2 = this.P;
                if (z2) {
                    list2.add(interfaceC5173jC1);
                } else if (interfaceC5173jC1 instanceof CK1) {
                    list2.remove(((CK1) interfaceC5173jC1).a);
                } else if (interfaceC5173jC1 instanceof AK1) {
                    list2.remove(((AK1) interfaceC5173jC1).a);
                }
                this.Q.setValue(Boolean.valueOf(!list2.isEmpty()));
                break;
        }
        return UG2.a;
    }
}
