package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: renamed from: Uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2101Uf extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ byte[] T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2101Uf(Context context, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2101Uf) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2101Uf(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        C2517Yf c2517Yf = C2517Yf.a;
        Context context = this.S;
        byte[] bArr = this.T;
        try {
            File file = new File(context.getCacheDir(), "share");
            file.mkdirs();
            long jCurrentTimeMillis = System.currentTimeMillis();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (jCurrentTimeMillis - file2.lastModified() > 3600000) {
                        try {
                            file2.delete();
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            File file3 = new File(file, "edit_" + jCurrentTimeMillis + "_" + C2517Yf.c.incrementAndGet() + ".jpg");
            AbstractC3946ed0.p(file3, bArr);
            String packageName = context.getPackageName();
            StringBuilder sb = new StringBuilder();
            sb.append(packageName);
            sb.append(".fileprovider");
            nu1 = FileProvider.d(context, sb.toString(), file3);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (Uri) nu1;
    }
}
