package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: m11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5925m11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5925m11(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5925m11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5925m11 c5925m11 = new C5925m11(this.V, interfaceC4174fU);
        c5925m11.U = obj;
        return c5925m11;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        QR2 qr2;
        Throwable th;
        String str;
        Object nu1;
        String str2;
        String str3;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                str = this.S;
                qr2 = (QR2) this.U;
                try {
                    Gg3.i(obj);
                } catch (Throwable th2) {
                    th = th2;
                    nu1 = new NU1(th);
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = this.S;
                str = (String) this.U;
                Gg3.i(obj);
            }
            str3 = (String) obj;
            if (str3 != null) {
                GD0 gd0 = MayaForegroundService.T5;
                if (!AbstractC8011tn2.o(str3)) {
                    MayaForegroundService.k7 = str3;
                    MayaForegroundService.l7 = System.currentTimeMillis();
                }
            } else {
                GD0 gd1 = MayaForegroundService.T5;
                str3 = MayaForegroundService.k7;
                if (str3 != null || System.currentTimeMillis() - MayaForegroundService.l7 >= 1800000) {
                    str3 = null;
                }
            }
            C2544Yl2 c2544Yl2 = MayaForegroundService.i7;
            GD0 gd2 = MayaForegroundService.T5;
            String strK = GD0.k(str, str2, str3);
            c2544Yl2.getClass();
            c2544Yl2.j(null, strK);
            return UG2.a;
        }
        Gg3.i(obj);
        QQ0 qq0 = new QQ0(this.V.getApplicationContext());
        QR2 qr3 = new QR2(qq0);
        String str4 = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
        try {
            this.U = qr3;
            this.S = str4;
            this.T = 1;
            Object objE = qq0.e(4000L, this);
            if (objE == xu) {
                return xu;
            }
            qr2 = qr3;
            obj = objE;
            str = str4;
        } catch (Throwable th3) {
            qr2 = qr3;
            th = th3;
            str = str4;
            nu1 = new NU1(th);
        }
        nu1 = (String) obj;
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str5 = (String) nu1;
        C5657l11 c5657l11 = new C5657l11(qr2, null);
        this.U = str;
        this.S = str5;
        this.T = 2;
        Object objQ = AbstractC6885pb3.q(4000L, c5657l11, this);
        if (objQ == xu) {
            return xu;
        }
        str2 = str5;
        obj = objQ;
        str3 = (String) obj;
        if (str3 != null) {
            GD0 gd3 = MayaForegroundService.T5;
            if (!AbstractC8011tn2.o(str3)) {
                MayaForegroundService.k7 = str3;
                MayaForegroundService.l7 = System.currentTimeMillis();
            }
        } else {
            GD0 gd4 = MayaForegroundService.T5;
            str3 = MayaForegroundService.k7;
            if (str3 != null) {
                str3 = null;
            } else {
                str3 = null;
            }
        }
        C2544Yl2 c2544Yl3 = MayaForegroundService.i7;
        GD0 gd5 = MayaForegroundService.T5;
        String strK2 = GD0.k(str, str2, str3);
        c2544Yl3.getClass();
        c2544Yl3.j(null, strK2);
        return UG2.a;
    }
}
