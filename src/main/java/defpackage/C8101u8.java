package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: u8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8101u8 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8101u8(Context context, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                SharedPreferences.Editor editorEdit = this.Q.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                editorEdit.putString("voice", "live");
                editorEdit.apply();
                K7.d.a();
                this.R.a();
                break;
            case 1:
                SharedPreferences.Editor editorEdit2 = this.Q.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                editorEdit2.putString("voice", "live");
                editorEdit2.apply();
                K7.d.a();
                this.R.a();
                break;
            case 2:
                C7191qj1.U = true;
                new Thread(new RunnableC3256c3(this.Q, 2), "hstt-retire").start();
                this.R.a();
                break;
            case 3:
                C2544Yl2 c2544Yl2 = C9106xt1.a;
                C9106xt1.a(this.Q, EnumC9642zt1.W, 0, null, 12);
                this.R.a();
                break;
            default:
                SharedPreferences.Editor editorEdit3 = this.Q.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                editorEdit3.putString("voice", "ultra");
                editorEdit3.apply();
                K7.d.a();
                this.R.a();
                break;
        }
        return UG2.a;
    }
}
