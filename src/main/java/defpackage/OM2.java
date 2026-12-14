package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class OM2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OM2(int i, Context context, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk1, int i2) {
        super(0);
        this.P = i2;
        this.Q = i;
        this.R = context;
        this.S = c1833Rq;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                if (this.Q != 1) {
                    Context context = this.R;
                    SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    editorEdit.putString("llm_routing", "fastest");
                    editorEdit.apply();
                    K7.d.a();
                    AbstractC6827pN2.g(this.S, context, this.T);
                }
                break;
            default:
                if (this.Q != 2) {
                    Context context2 = this.R;
                    SharedPreferences.Editor editorEdit2 = context2.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    editorEdit2.putString("llm_routing", "default");
                    editorEdit2.apply();
                    K7.d.a();
                    AbstractC6827pN2.g(this.S, context2, this.T);
                }
                break;
        }
        return UG2.a;
    }
}
