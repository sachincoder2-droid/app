package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3189bn extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3189bn(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3189bn) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3189bn(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            C4273fq1 c4273fq1 = (C4273fq1) C3456cn.c.getValue();
            KT1 kt1 = new KT1();
            kt1.f("https://getmaya.online/avatar/catalog.json");
            GU1 gu1F = c4273fq1.b(kt1.a()).f();
            try {
                if (!gu1F.c()) {
                    C2337Wm c2337Wm = new C2337Wm("HTTP " + gu1F.R);
                    AbstractC8254uh3.a(gu1F, null);
                    return c2337Wm;
                }
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                AbstractC8254uh3.a(gu1F, null);
                C2233Vm c2233Vm = C2233Vm.a;
                if (strY == null) {
                    return c2233Vm;
                }
                C2129Um c2129Um = C2129Um.a;
                ArrayList arrayListF = C2129Um.f(strY);
                if (arrayListF == null) {
                    return c2233Vm;
                }
                Bb3.o(new File(this.S.getFilesDir(), "avatar_catalog.json"), strY);
                List listE = C2129Um.e(arrayListF);
                C3456cn.b = listE;
                return new C2441Xm(listE.size());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            String message = th3.getMessage();
            if (message == null) {
                message = "no connection";
            }
            return new C2337Wm(message);
        }
    }
}
