package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.InputStream;

/* JADX INFO: renamed from: i41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4870i41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ ContentResolver V;
    public final /* synthetic */ Uri W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C3679dd0 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ MayaForegroundService b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4870i41(boolean z, boolean z2, ContentResolver contentResolver, Uri uri, String str, C3679dd0 c3679dd0, String str2, String str3, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = z2;
        this.V = contentResolver;
        this.W = uri;
        this.X = str;
        this.Y = c3679dd0;
        this.Z = str2;
        this.a0 = str3;
        this.b0 = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4870i41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4870i41(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        byte[] bArr;
        String str;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                    return (AbstractC2402Xc0) obj;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                return (AbstractC2402Xc0) obj;
            }
            Gg3.i(obj);
            C3679dd0 c3679dd0 = this.Y;
            MayaForegroundService mayaForegroundService = this.b0;
            Uri uri = this.W;
            ContentResolver contentResolver = this.V;
            boolean z = this.T;
            String str2 = null;
            if (!z && !this.U) {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        byte[] bArrS0 = MayaForegroundService.s0(mayaForegroundService, inputStreamOpenInputStream, 480000);
                        AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                        str2 = new String(bArrS0, SD.a);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                            throw th2;
                        }
                    }
                }
                if (str2 == null) {
                    str2 = "";
                }
                if (AbstractC8011tn2.o(str2)) {
                    return new C2194Vc0("File khaali lag rahi hai.");
                }
                String str3 = this.Z;
                String strP0 = AbstractC5868ln2.p0(120000, str2);
                String str4 = this.a0;
                this.S = 2;
                c3679dd0.getClass();
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2506Yc0(c3679dd0, strP0, str3, null, str4, "text/plain", null), this);
                if (obj == xu) {
                    return xu;
                }
                return (AbstractC2402Xc0) obj;
            }
            InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream2 != null) {
                try {
                    byte[] bArrS1 = MayaForegroundService.s0(mayaForegroundService, inputStreamOpenInputStream2, 15728641);
                    AbstractC8254uh3.a(inputStreamOpenInputStream2, null);
                    bArr = bArrS1;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC8254uh3.a(inputStreamOpenInputStream2, th3);
                        throw th4;
                    }
                }
            } else {
                bArr = null;
            }
            if (z) {
                str = "application/pdf";
            } else {
                str = this.X;
                if (AbstractC8011tn2.o(str)) {
                    str = "image/jpeg";
                }
            }
            String str5 = str;
            if (bArr != null && bArr.length != 0) {
                if (bArr.length > 15728640) {
                    return new C2194Vc0("File badi hai (~" + (bArr.length / 1048576) + " MB) — 15 MB tak ki bhejo.");
                }
                String str6 = this.Z;
                String str7 = this.a0;
                this.S = 1;
                c3679dd0.getClass();
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2506Yc0(c3679dd0, null, str6, bArr, str7, str5, null), this);
                if (obj == xu) {
                    return xu;
                }
                return (AbstractC2402Xc0) obj;
            }
            return new C2194Vc0("File khul nahi paayi.");
        } catch (Exception e) {
            return new C2194Vc0(AbstractC1329Mu.h("File read error: ", e.getMessage()));
        } catch (OutOfMemoryError unused) {
            return new C2194Vc0("File itni badi hai ki phone me khul nahi paayi.");
        }
    }
}
