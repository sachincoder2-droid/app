package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: renamed from: l83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5694l83 extends P63 {
    public final C4771hh1 P;

    public C5694l83(C4771hh1 c4771hh1) {
        super(4);
        this.P = c4771hh1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    @Override // defpackage.P63
    public final Object r(Object obj) {
        Oc3 c5560ke3;
        C2137Uo c2137Uo = (C2137Uo) obj;
        C4771hh1 c4771hh1 = this.P;
        Context contextB = c4771hh1.b();
        Ei3 ei3E = Ji3.e(true != I03.c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning");
        C4063f33 c4063f33 = C5560ke3.h;
        if (C4869i40.a(contextB, ModuleDescriptor.MODULE_ID) > 0) {
            c5560ke3 = new C5560ke3(contextB, c2137Uo, ei3E);
        } else {
            C0155Bm0.b.getClass();
            if (C0155Bm0.a(contextB) >= 204500000) {
                c5560ke3 = new C5560ke3(contextB, c2137Uo, ei3E);
            } else {
                TR tr = new TR();
                MZ2 mz2 = new MZ2();
                tr.c = mz2;
                tr.b = contextB;
                mz2.O = 0;
                tr.d = ei3E;
                c5560ke3 = tr;
            }
        }
        return new Mb3(c4771hh1, c2137Uo, c5560ke3, ei3E);
    }
}
