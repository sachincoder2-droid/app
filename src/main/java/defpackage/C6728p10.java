package defpackage;

import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: p10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6728p10 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public InterfaceC0460Ek1 S;
    public C6996q10 T;
    public File U;
    public String V;
    public String W;
    public int X;
    public final /* synthetic */ C6996q10 Y;
    public final /* synthetic */ File Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ String b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6728p10(C6996q10 c6996q10, File file, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.Y = c6996q10;
        this.Z = file;
        this.a0 = str;
        this.b0 = str2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str = this.a0;
        String str2 = this.b0;
        return new C6728p10(this.Y, this.Z, str, str2, (InterfaceC4174fU) obj).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C6996q10 c6996q10;
        File file;
        String str;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        String str2;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C6996q10 c6996q11;
        XU xu = XU.O;
        int i = this.X;
        try {
            if (i == 0) {
                Gg3.i(obj);
                LQ1 lq1 = C6996q10.f;
                c6996q10 = this.Y;
                c6996q10.getClass();
                ConcurrentHashMap concurrentHashMap = C6996q10.h;
                file = this.Z;
                InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) concurrentHashMap.computeIfAbsent(file.getAbsolutePath(), new C5388k10());
                this.S = interfaceC0460Ek3;
                this.T = c6996q10;
                this.U = file;
                String str3 = this.a0;
                this.V = str3;
                String str4 = this.b0;
                this.W = str4;
                this.X = 1;
                if (((C0772Hk1) interfaceC0460Ek3).d(this, null) == xu) {
                    return xu;
                }
                str = str3;
                interfaceC0460Ek1 = interfaceC0460Ek3;
                str2 = str4;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6996q11 = this.T;
                    interfaceC0460Ek2 = this.S;
                    try {
                        Gg3.i(obj);
                        LQ1 lq2 = C6996q10.f;
                        c6996q11.getClass();
                        JSONObject jSONObjectG = C6996q10.g((AbstractC4318g10) obj);
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return jSONObjectG;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                str2 = this.W;
                str = this.V;
                file = this.U;
                C6996q10 c6996q12 = this.T;
                interfaceC0460Ek1 = this.S;
                Gg3.i(obj);
                c6996q10 = c6996q12;
            }
            this.S = interfaceC0460Ek1;
            this.T = c6996q10;
            this.U = null;
            this.V = null;
            this.W = null;
            this.X = 2;
            Object objE = C6996q10.e(c6996q10, file, str, str2, this);
            if (objE == xu) {
                return xu;
            }
            c6996q11 = c6996q10;
            obj = objE;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            LQ1 lq3 = C6996q10.f;
            c6996q11.getClass();
            JSONObject jSONObjectG2 = C6996q10.g((AbstractC4318g10) obj);
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return jSONObjectG2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }
}
