package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: v8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8369v8 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C8369v8(Context context, HH0 hh0, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = context;
        this.R = (InterfaceC0035Ai0) hh0;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                EnumC2427Xi1 enumC2427Xi1 = (EnumC2427Xi1) obj;
                SharedPreferences.Editor editorD = AbstractC0094Ax.d(0, this.Q, "maya_agentic");
                editorD.putString("live_voice_model", enumC2427Xi1.O);
                editorD.apply();
                K7.d.a();
                EnumC2427Xi1 enumC2427Xi2 = AbstractC2531Yi1.a;
                AbstractC2531Yi1.a = enumC2427Xi1;
                this.S.setValue(enumC2427Xi1);
                this.R.a();
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Context context = this.Q;
                SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                editorEdit.putBoolean("llm_think", zBooleanValue);
                editorEdit.apply();
                K7.d.a();
                AbstractC6827pN2.g(this.R, context, this.S);
                break;
        }
        return UG2.a;
    }
}
