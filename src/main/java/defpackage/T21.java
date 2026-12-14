package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class T21 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaForegroundService Q;
    public final /* synthetic */ NR1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T21(MayaForegroundService mayaForegroundService, NR1 nr1, int i) {
        super(1);
        this.P = i;
        this.Q = mayaForegroundService;
        this.R = nr1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                String str = (String) obj;
                MayaForegroundService mayaForegroundService = this.Q;
                boolean z = false;
                if (mayaForegroundService.P != null && !mayaForegroundService.e0 && !(this.R.B instanceof C0922Iw)) {
                    String strI2 = MayaForegroundService.I2("servicePcNews", new C5911ly1("news", str), new C5911ly1("lang", this.Q.Q3()));
                    if (strI2 != null) {
                        MayaForegroundService mayaForegroundService2 = this.Q;
                        AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new S21(null, mayaForegroundService2, strI2), 3);
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                String str2 = (String) obj;
                MayaForegroundService mayaForegroundService3 = this.Q;
                AbstractC5030if3.f(mayaForegroundService3.O, null, 0, new U21(mayaForegroundService3, null), 3);
                if (str2.equals("incoming")) {
                    MayaForegroundService mayaForegroundService4 = this.Q;
                    AbstractC5030if3.f(mayaForegroundService4.O, null, 0, new V21(mayaForegroundService4, null), 3);
                } else if ((str2.equals("connected") || str2.equals("role_changed")) && this.R.r().equals("duet")) {
                    MayaForegroundService mayaForegroundService5 = this.Q;
                    if (mayaForegroundService5.P == null) {
                        mayaForegroundService5.Q = true;
                    }
                    MayaForegroundService mayaForegroundService6 = this.Q;
                    boolean zP = this.R.p();
                    AbstractC5030if3.f(mayaForegroundService6.O, null, 0, new I51(null, mayaForegroundService6, this.R.o(), zP), 3);
                } else if (str2.equals("connected") && this.R.r().equals("caller")) {
                    MayaForegroundService mayaForegroundService7 = this.Q;
                    AbstractC5030if3.f(mayaForegroundService7.O, null, 0, new W21(mayaForegroundService7, null), 3);
                } else if (str2.equals("ended")) {
                    MayaForegroundService mayaForegroundService8 = this.Q;
                    AbstractC5030if3.f(mayaForegroundService8.O, null, 0, new C5677l51(mayaForegroundService8, null), 3);
                }
                return UG2.a;
        }
    }
}
