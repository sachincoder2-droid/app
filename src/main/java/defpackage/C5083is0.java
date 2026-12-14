package defpackage;

import java.net.InetAddress;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: is0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5083is0 implements InterfaceC5977mC0 {
    public final /* synthetic */ int a;

    public /* synthetic */ C5083is0(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC5977mC0
    public final GU1 a(C9488zJ0 c9488zJ0) throws C2591Yx1, C5350js0 {
        InetAddress inetAddress;
        Object objA;
        InetAddress inetAddress2;
        String hostAddress = null;
        switch (this.a) {
            case 0:
                Z70 z70 = (Z70) c9488zJ0.h;
                C5490kO1 c5490kO1 = z70 != null ? (C5490kO1) z70.h : null;
                if (c5490kO1 != null && (inetAddress = c5490kO1.d.getInetAddress()) != null) {
                    hostAddress = inetAddress.getHostAddress();
                }
                List list = AbstractC7226qs0.a;
                LT1 lt1 = (LT1) c9488zJ0.i;
                AbstractC6958ps0 abstractC6958ps0C = hostAddress != null ? AbstractC7226qs0.c(hostAddress) : AbstractC7226qs0.b(lt1.a.d);
                if (abstractC6958ps0C instanceof C6154ms0) {
                    throw new C5350js0(NK.h(AbstractC6079mb1.i(lt1.a.d, " ("), ((C6154ms0) abstractC6958ps0C).a, ") - yahan request nahi bhejti"));
                }
                return c9488zJ0.f(lt1);
            default:
                Z70 z71 = (Z70) c9488zJ0.h;
                C5490kO1 c5490kO2 = z71 != null ? (C5490kO1) z71.h : null;
                if (c5490kO2 != null && (inetAddress2 = c5490kO2.d.getInetAddress()) != null) {
                    hostAddress = inetAddress2.getHostAddress();
                }
                Set set = AbstractC4037ey1.a;
                LT1 lt2 = (LT1) c9488zJ0.i;
                if (hostAddress != null) {
                    String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(hostAddress).toString(), '[', ']');
                    String lowerCase = AbstractC5868ln2.l0(strT0, '%', strT0).toLowerCase(Locale.ROOT);
                    if (lowerCase.length() == 0) {
                        objA = new C3502cy1("address khaali hai");
                    } else {
                        int[] iArrB = AbstractC4037ey1.b(lowerCase);
                        if (iArrB != null) {
                            objA = AbstractC4037ey1.c(lowerCase, iArrB);
                        } else {
                            objA = AbstractC5868ln2.K(lowerCase, ':', 0, false, 6) >= 0 ? AbstractC4037ey1.d(lowerCase) : new C3502cy1(AbstractC6079mb1.e("\"", hostAddress, "\" address jaisa nahi hai"));
                        }
                    }
                } else {
                    objA = AbstractC4037ey1.a(lt2.a.d);
                }
                if (!(objA instanceof C3234by1)) {
                    return c9488zJ0.f(lt2);
                }
                StringBuilder sbI = AbstractC6079mb1.i(lt2.a.d, " - ");
                sbI.append(((C3234by1) objA).a);
                throw new C2591Yx1(sbI.toString());
        }
    }
}
