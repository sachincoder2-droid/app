package defpackage;

import android.net.Uri;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4445gU2 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public Object S;
    public C7658sU2 T;
    public int U;
    public final /* synthetic */ C7658sU2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ C9036xd1 Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ String d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4445gU2(C7658sU2 c7658sU2, String str, String str2, boolean z, C9036xd1 c9036xd1, String str3, boolean z2, boolean z3, String str4, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.V = c7658sU2;
        this.W = str;
        this.X = str2;
        this.Y = z;
        this.Z = c9036xd1;
        this.a0 = str3;
        this.b0 = z2;
        this.c0 = z3;
        this.d0 = str4;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = this.c0;
        String str = this.d0;
        return new C4445gU2(this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, z, str, (InterfaceC4174fU) obj).u(UG2.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        C7658sU2 c7658sU2;
        JSONObject jSONObjectR;
        JSONObject jSONObject;
        C1704Qj2 c1704Qj2;
        XU xu = XU.O;
        int i = this.U;
        String str2 = this.X;
        C7658sU2 c7658sU3 = this.V;
        if (i != 0) {
            if (i == 1) {
                c7658sU2 = this.T;
                str = (String) this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject = (JSONObject) this.S;
                Gg3.i(obj);
            }
            jSONObjectR = jSONObject;
            if (this.c0) {
                K42 k42 = K42.a;
                K42.n(str2, this.d0, jSONObjectR.optBoolean("success"));
                if (jSONObjectR.optBoolean("success")) {
                    C3520d20 c3520d20 = C7658sU2.o;
                    c7658sU3.getClass();
                    c1704Qj2 = C7658sU2.q;
                    synchronized (c1704Qj2) {
                        ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str2));
                    }
                }
            }
            return jSONObjectR;
        }
        Gg3.i(obj);
        if (ZS1.c(c7658sU3.i, this.W)) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye file '", str2, "' ko abhi bheji hi thi — dobara nahi bhej rahi (repeat rok diya)."), true);
        }
        String strM = C7658sU2.m();
        ET2 et2F = c7658sU3.f(this.Y);
        C9036xd1 c9036xd1 = this.Z;
        Uri uri = c9036xd1.b;
        String str3 = c9036xd1.d;
        this.S = strM;
        this.T = c7658sU3;
        this.U = 1;
        Object objO = et2F.O(this.X, uri, str3, this.a0, this.b0, this);
        if (objO == xu) {
            return xu;
        }
        str = strM;
        obj = objO;
        c7658sU2 = c7658sU3;
        C3520d20 c3520d21 = C7658sU2.o;
        c7658sU2.getClass();
        jSONObjectR = C7658sU2.r((TS2) obj);
        if (jSONObjectR.optBoolean("success")) {
            this.S = jSONObjectR;
            this.T = null;
            this.U = 2;
            if (c7658sU3.o(str, this) == xu) {
                return xu;
            }
            jSONObject = jSONObjectR;
            jSONObjectR = jSONObject;
        } else {
            c7658sU3.i.b(this.W);
        }
        if (this.c0) {
            K42 k43 = K42.a;
            K42.n(str2, this.d0, jSONObjectR.optBoolean("success"));
            if (jSONObjectR.optBoolean("success")) {
                C3520d20 c3520d22 = C7658sU2.o;
                c7658sU3.getClass();
                c1704Qj2 = C7658sU2.q;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str2));
                }
            }
        }
        return jSONObjectR;
    }
}
