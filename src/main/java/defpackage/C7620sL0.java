package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7620sL0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ long S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7620sL0(C7081qK0 c7081qK0, JK0 jk0, long j, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.P = 1;
        this.Q = c7081qK0;
        this.R = jk0;
        this.S = j;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        Object obj = this.R;
        long j = this.S;
        Object obj2 = this.Q;
        Object obj3 = this.T;
        switch (this.P) {
            case 0:
                FL0.e((C7081qK0) ((InterfaceC0139Bi0) obj2), j, (JK0) obj, (NK0) obj3);
                return ug2;
            case 1:
                JK0 jk0 = (JK0) obj;
                List list = jk0.l;
                Map map = FL0.a;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj3;
                ((InterfaceC0139Bi0) obj2).k(JK0.a(jk0, 0L, 0L, null, null, null, null, null, null, null, null, null, AbstractC6552oM.m0(40, AbstractC6552oM.d0(new KK0(j, AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString()), list)), 0L, 0L, 0L, 0L, 0, 129023));
                interfaceC6123mk1.setValue("");
                return ug2;
            case 2:
                return U73.b(((C5970mA1) obj3).a, "PUT", "/files/" + ((String) obj2) + "/chunk?offset=" + j, (byte[]) obj, "application/octet-stream", null, 16);
            default:
                return U73.b(((C5970mA1) obj3).a, "PUT", "/files/" + ((C5766lQ1) obj2).O + "/chunk?offset=" + j, (byte[]) obj, "application/octet-stream", null, 16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7620sL0(Object obj, Serializable serializable, long j, Object obj2, int i) {
        super(0);
        this.P = i;
        this.T = obj;
        this.Q = serializable;
        this.S = j;
        this.R = obj2;
    }
}
