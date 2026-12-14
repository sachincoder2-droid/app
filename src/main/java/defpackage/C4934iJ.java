package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: iJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4934iJ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C5468kJ U;
    public final /* synthetic */ Uri V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4934iJ(String str, C5468kJ c5468kJ, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c5468kJ;
        this.V = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4934iJ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4934iJ c4934iJ = new C4934iJ(this.T, this.U, this.V, interfaceC4174fU);
        c4934iJ.S = obj;
        return c4934iJ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        Object nu1;
        Gg3.i(obj);
        Locale locale = Locale.ROOT;
        String str = this.T;
        String lowerCase = str.toLowerCase(locale);
        List list = C5468kJ.h;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (AbstractC8011tn2.l(lowerCase, (String) it.next(), false)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        try {
            InputStream inputStreamOpenInputStream = this.U.a.getContentResolver().openInputStream(this.V);
            if (inputStreamOpenInputStream != null) {
                try {
                    if (z) {
                        List listM = AbstractC0450Ei.M(4194304, AbstractC9048xf3.g(inputStreamOpenInputStream));
                        byte[] bArr = new byte[listM.size()];
                        Iterator it2 = listM.iterator();
                        while (it2.hasNext()) {
                            bArr[i] = ((Number) it2.next()).byteValue();
                            i++;
                        }
                        nu1 = new C2792aJ(str, "", Base64.encodeToString(bArr, 2));
                    } else if (XJ.c(str)) {
                        nu1 = new C2792aJ(str, AbstractC5868ln2.p0(40000, new String(AbstractC9048xf3.g(inputStreamOpenInputStream), SD.a)), "");
                    } else {
                        List list2 = C5468kJ.i;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it3 = list2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    if (AbstractC8011tn2.l(lowerCase, (String) it3.next(), false)) {
                                        nu1 = new C2792aJ(str, AbstractC5868ln2.p0(40000, new String(AbstractC9048xf3.g(inputStreamOpenInputStream), SD.a)), "");
                                    }
                                }
                            }
                        }
                        nu1 = null;
                    }
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
