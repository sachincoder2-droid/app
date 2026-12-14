package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class AS extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AS(Context context, C1199Ln0 c1199Ln0, boolean z, CG2 cg2, String str, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.S = context;
        this.T = c1199Ln0;
        this.Q = z;
        this.U = cg2;
        this.R = str;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                if (this.Q) {
                    C2628Zg2 c2628Zg2 = (C2628Zg2) this.S;
                    String str = this.R;
                    if (c2628Zg2.contains(str)) {
                        c2628Zg2.remove(str);
                    } else {
                        c2628Zg2.add(str);
                    }
                } else {
                    FS fs = (FS) this.U;
                    ((InterfaceC0139Bi0) this.T).k(Collections.singletonList(new C9465zD1(fs.a, AbstractC6384ni3.c(fs.b))));
                    ((InterfaceC0035Ai0) this.V).a();
                }
                break;
            default:
                C2238Vn0 c2238Vn0 = C2238Vn0.a;
                String str2 = ((C1199Ln0) this.T).a;
                c2238Vn0.g(str2);
                AbstractC5030if3.f(C2238Vn0.c, null, 0, new C1822Rn0(null, ((Context) this.S).getApplicationContext(), str2), 3);
                boolean z = this.Q;
                String str3 = this.R;
                CG2 cg2 = (CG2) this.U;
                ((InterfaceC6123mk1) this.V).setValue(z ? cg2.a(new Object[]{str3}, R.string.settings_voice_guardian_deleted_in_use) : cg2.a(new Object[]{str3}, R.string.settings_voice_guardian_deleted));
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AS(boolean z, C2628Zg2 c2628Zg2, String str, InterfaceC0139Bi0 interfaceC0139Bi0, FS fs, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(0);
        this.Q = z;
        this.S = c2628Zg2;
        this.R = str;
        this.T = interfaceC0139Bi0;
        this.U = fs;
        this.V = interfaceC0035Ai0;
    }
}
