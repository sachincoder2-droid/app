package defpackage;

import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.InputStream;
import java.util.Set;

/* JADX INFO: renamed from: t41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7815t41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ Uri U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7815t41(MayaForegroundService mayaForegroundService, Uri uri, String str, String str2, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = uri;
        this.V = str;
        this.W = str2;
        this.X = z;
        this.Y = z2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7815t41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7815t41(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        byte[] bArr;
        String str;
        Object c0020Ae1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InputStream inputStreamOpenInputStream = this.T.getContentResolver().openInputStream(this.U);
                if (inputStreamOpenInputStream != null) {
                    try {
                        byte[] bArrS0 = MayaForegroundService.s0(this.T, inputStreamOpenInputStream, 15728641);
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        bArr = bArrS0;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    bArr = null;
                }
                if (bArr != null && bArr.length != 0) {
                    if (bArr.length > 15728640) {
                        c0020Ae1 = new C0020Ae1("file too big");
                    } else {
                        Set set = C3685de1.c;
                        AbstractC4321g13.h(this.T.getApplicationContext(), this.V, this.W, bArr);
                        if (this.X) {
                            str = "application/pdf";
                        } else if (this.Y) {
                            str = this.W;
                            if (AbstractC8011tn2.o(str)) {
                                str = "image/jpeg";
                            }
                        } else {
                            str = this.W;
                        }
                        String str2 = str;
                        C3685de1 c3685de1 = new C3685de1(this.T.getApplicationContext());
                        String str3 = this.V;
                        InterfaceC0659Gi0 interfaceC0659Gi0 = this.T.s4;
                        this.S = 1;
                        obj = c3685de1.a(str3, str2, bArr, "", interfaceC0659Gi0, this);
                        if (obj == xu) {
                            return xu;
                        }
                    }
                    return c0020Ae1;
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            c0020Ae1 = (AbstractC0124Be1) obj;
            return c0020Ae1;
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            return new C0020Ae1("file too big");
        }
    }
}
