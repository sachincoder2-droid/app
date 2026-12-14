package defpackage;

import android.content.Context;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Mk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1291Mk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1291Mk1(List list, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = list;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = context;
        this.Z = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1291Mk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        return new C1291Mk1(this.U, (InterfaceC6123mk1) this.V, this.W, interfaceC6123mk1, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        List list;
        Object next;
        InterfaceC6123mk1 interfaceC6123mk1;
        C6442nx0 c6442nx0;
        C8585vx0 c8585vx0;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Z;
        if (i == 0) {
            Gg3.i(obj);
            DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
            String str = (String) this.V.getValue();
            if (str == null || (list = this.U) == null) {
                return ug2;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AbstractC6978px0 abstractC6978px0 = (AbstractC6978px0) next;
                c6442nx0 = abstractC6978px0 instanceof C6442nx0 ? (C6442nx0) abstractC6978px0 : null;
            } while (!AbstractC2894ag3.b((c6442nx0 == null || (c8585vx0 = c6442nx0.a) == null) ? null : c8585vx0.b, str));
            AbstractC6978px0 abstractC6978px1 = (AbstractC6978px0) next;
            if (abstractC6978px1 != null) {
                this.W.setValue(abstractC6978px1);
                C7950ta2.b.i(null);
            } else {
                InterfaceC6123mk1 interfaceC6123mk3 = this.X;
                if (!AbstractC2894ag3.b((String) interfaceC6123mk3.getValue(), str)) {
                    interfaceC6123mk3.setValue(str);
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C1188Lk1 c1188Lk1 = new C1188Lk1(this.Y, null);
                    this.S = interfaceC6123mk2;
                    this.T = 1;
                    obj = AbstractC5030if3.h(executorC8203uX, c1188Lk1, this);
                    if (obj == xu) {
                        return xu;
                    }
                    interfaceC6123mk1 = interfaceC6123mk2;
                }
            }
            return ug2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC6123mk1 = this.S;
        Gg3.i(obj);
        C8853wx0 c8853wx0 = (C8853wx0) obj;
        if (c8853wx0 == null) {
            DateTimeFormatter dateTimeFormatter2 = AbstractC2331Wk1.a;
            c8853wx0 = (C8853wx0) interfaceC6123mk2.getValue();
        }
        DateTimeFormatter dateTimeFormatter3 = AbstractC2331Wk1.a;
        interfaceC6123mk1.setValue(c8853wx0);
        return ug2;
    }
}
