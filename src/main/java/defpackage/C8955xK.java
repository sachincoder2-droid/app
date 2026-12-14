package defpackage;

import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: xK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8955xK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ HK T;
    public final /* synthetic */ C3064bK U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8955xK(HK hk, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = hk;
        this.U = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8955xK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8955xK c8955xK = new C8955xK(this.T, this.U, interfaceC4174fU);
        c8955xK.S = obj;
        return c8955xK;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        boolean zIsFile;
        Gg3.i(obj);
        HK hk = this.T;
        C4410gM c4410gM = hk.b;
        C3064bK c3064bK = this.U;
        List<String> listH = C4410gM.h(c4410gM, c3064bK.a);
        if (listH.isEmpty()) {
            return new C5472kK("", 0, false);
        }
        StringBuilder sb = new StringBuilder("Maya Code/");
        String str = c3064bK.a;
        sb.append(str);
        String string = sb.toString();
        int i = 0;
        for (String str2 : listH) {
            File file = new File(hk.b.d(str), str2);
            if (file.isFile()) {
                try {
                    if (Build.VERSION.SDK_INT >= 29) {
                        zIsFile = HK.c(hk, string, str2, file);
                    } else {
                        File file2 = new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), string), str2);
                        File parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        AbstractC3946ed0.g(file, file2, true, 4);
                        zIsFile = file2.isFile();
                    }
                    nu1 = Boolean.valueOf(zIsFile);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj2;
                }
                if (((Boolean) nu1).booleanValue()) {
                    i++;
                }
            }
        }
        return new C5472kK(AbstractC1329Mu.h("Documents/", string), i, i > 0);
    }
}
