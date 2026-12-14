package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: Mb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1254Mb0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1254Mb0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C1254Mb0 c1254Mb0 = (C1254Mb0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c1254Mb0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1254Mb0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        synchronized (C9561zb0.h) {
            Q50 q50 = Q50.O;
            C9561zb0.g(q50);
            C9561zb0.j = q50;
        }
        C3669db0 c3669db0 = AbstractC6078mb0.a;
        Context context = this.S;
        AbstractC6078mb0.a();
        AbstractC6078mb0.b();
        synchronized (Q90.m) {
            try {
                Q90 q90 = Q90.n;
                if (q90 != null) {
                    Q90.a(q90);
                }
                Q90.n = null;
                Q90 q91 = Q90.p;
                if (q91 != null) {
                    Q90.a(q91);
                }
                Q90.p = null;
                Q90.o = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        File[] fileArrListFiles = new File(context.getApplicationContext().getFilesDir(), "face_models").listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        C2544Yl2 c2544Yl2 = AbstractC6078mb0.e;
        C4472gb0 c4472gb0 = C4472gb0.a;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c4472gb0);
        C2544Yl2 c2544Yl3 = AbstractC6078mb0.i;
        c2544Yl3.getClass();
        c2544Yl3.j(null, c4472gb0);
        this.S.getSharedPreferences("maya_faces", 0).edit().remove("consent_v1").apply();
        return UG2.a;
    }
}
