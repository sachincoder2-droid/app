package defpackage;

import android.content.Context;
import com.getmaya.android.assistant.MayaVoiceInteractionService;

/* JADX INFO: renamed from: d92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3557d92 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3557d92(Context context, int i) {
        super(0);
        this.P = i;
        this.Q = context;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        boolean z = true;
        int i = 6;
        boolean z2 = false;
        switch (this.P) {
            case 0:
                boolean z3 = MayaVoiceInteractionService.O;
                T03.j(this.Q);
                return UG2.a;
            case 1:
                AbstractC6761p73.e(this.Q);
                return UG2.a;
            case 2:
                C2544Yl2 c2544Yl2 = C9106xt1.a;
                C9106xt1.a(this.Q, EnumC9642zt1.O, 0, null, 12);
                return UG2.a;
            case 3:
                C3639dU c3639dU = AbstractC1698Qi0.a;
                Context context = this.Q;
                AbstractC1698Qi0.b(context, "KEYGUIDE link from=wizard");
                AbstractC3702dh3.b(context, "https://aistudio.google.com/apikey");
                return UG2.a;
            case 4:
                C2544Yl2 c2544Yl3 = C9106xt1.a;
                C9106xt1.a(this.Q, EnumC9642zt1.R, 0, null, 12);
                return UG2.a;
            case 5:
                AbstractC6761p73.a(this.Q);
                return UG2.a;
            case 6:
                AbstractC6761p73.a(this.Q);
                return UG2.a;
            case 7:
                S72 s72D = S72.g.d(this.Q.getApplicationContext());
                try {
                    if (!s72D.s() && !(!AbstractC8011tn2.o(s72D.f()))) {
                        z = false;
                    }
                    z2 = z;
                } catch (Exception unused) {
                }
                return T03.h(Boolean.valueOf(z2), H53.Y);
            case 8:
                C0673Gl2 c0673Gl2 = C0673Gl2.a;
                return Boolean.valueOf(C0673Gl2.c(this.Q));
            case 9:
                C2544Yl2 c2544Yl4 = AbstractC8319ux2.a;
                AbstractC8319ux2.c(this.Q, true);
                return UG2.a;
            case 10:
                C3770dy2 c3770dy2 = C3770dy2.a;
                Context context2 = this.Q;
                C3770dy2.j(context2, context2);
                return UG2.a;
            case 11:
                C3770dy2 c3770dy3 = C3770dy2.a;
                C3770dy2.a(this.Q);
                return UG2.a;
            case 12:
                C3770dy2 c3770dy4 = C3770dy2.a;
                C3770dy2.a(this.Q);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C3770dy2 c3770dy5 = C3770dy2.a;
                Context context3 = this.Q;
                C3770dy2.j(context3, context3);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C9126xy1 c9126xy1 = AbstractC7282r5.a;
                AbstractC7282r5.b(this.Q, null);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C4506gi c4506gi = C4506gi.a;
                F91 f91 = AbstractC8227uc1.b;
                C4506gi.b.setValue(f91);
                String str = f91.a;
                Context context4 = this.Q;
                C4506gi.f(context4, "palette", str);
                EnumC4319g11.R.getClass();
                EnumC4319g11 enumC4319g11 = EnumC4319g11.S;
                C4506gi.c.setValue(enumC4319g11);
                C4506gi.f(context4, "font", enumC4319g11.O);
                EnumC7691sc1.S.getClass();
                EnumC7691sc1 enumC7691sc1 = EnumC7691sc1.T;
                C4506gi.d.setValue(enumC7691sc1);
                C4506gi.f(context4, "text_scale", enumC7691sc1.O);
                EnumC3516d11.R.getClass();
                EnumC3516d11 enumC3516d11 = EnumC3516d11.S;
                C4506gi.e.setValue(enumC3516d11);
                C4506gi.f(context4, "corners", enumC3516d11.O);
                EnumC7423rc1.R.getClass();
                EnumC7423rc1 enumC7423rc1 = EnumC7423rc1.S;
                C4506gi.f.setValue(enumC7423rc1);
                C4506gi.f(context4, "surface_style", enumC7423rc1.O);
                return UG2.a;
            case 16:
                C8938xF2 c8938xF2 = C8938xF2.O;
                C8938xF2.T.execute(new RunnableC3256c3(this.Q.getApplicationContext(), i));
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C8938xF2 c8938xF3 = C8938xF2.O;
                C8938xF2.T.execute(new RunnableC3256c3(this.Q.getApplicationContext(), i));
                return UG2.a;
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(AbstractC3702dh3.b(this.Q, "https://getmaya.online/android"));
            default:
                AbstractC3702dh3.b(this.Q, AbstractC3708dj.j(WM0.x, "/dashboard"));
                return UG2.a;
        }
    }
}
