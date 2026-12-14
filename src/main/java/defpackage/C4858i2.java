package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4858i2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5124j2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4858i2(C5124j2 c5124j2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5124j2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4858i2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4858i2 c4858i2 = new C4858i2(this.U, interfaceC4174fU);
        c4858i2.T = obj;
        return c4858i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055 A[Catch: all -> 0x0058, TRY_LEAVE, TryCatch #1 {all -> 0x0058, blocks: (B:16:0x0051, B:18:0x0055), top: B:25:0x0051 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        XU xu = XU.O;
        int i = this.S;
        C5124j2 c5124j2 = this.U;
        try {
            try {
                if (i == 0) {
                    Gg3.i(obj);
                    if (c5124j2.i()) {
                        JSONObject jSONObject = new JSONObject();
                        this.S = 1;
                        obj = AbstractC5030if3.h(AbstractC5651l00.b, new R1(c5124j2, "POST", "/auth/unlink-device", jSONObject, null), this);
                        if (obj == xu) {
                            return xu;
                        }
                    }
                    c5124j2.h().edit().clear().apply();
                    interfaceC0035Ai0 = c5124j2.e;
                    if (interfaceC0035Ai0 != null) {
                        interfaceC0035Ai0.a();
                    }
                    return UG2.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            } catch (Throwable unused) {
            }
            interfaceC0035Ai0 = c5124j2.e;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        } catch (Throwable unused2) {
        }
        c5124j2.h().edit().clear().apply();
        return UG2.a;
    }
}
