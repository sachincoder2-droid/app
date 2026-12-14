package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: renamed from: Pk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1603Pk1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603Pk1(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1603Pk1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1603Pk1(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        Context context = this.S;
        String str = this.T;
        try {
            if (AbstractC8011tn2.u(str, "content://", false)) {
                nu1 = Uri.parse(str);
            } else {
                File file = new File(str);
                if (file.isFile()) {
                    File file2 = new File(context.getCacheDir(), "backups");
                    file2.mkdirs();
                    File file3 = new File(file2, "picture_" + file.getName());
                    AbstractC3946ed0.g(file, file3, true, 4);
                    nu1 = FileProvider.d(context, context.getPackageName() + ".fileprovider", file3);
                } else {
                    nu1 = null;
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (Uri) (nu1 instanceof NU1 ? null : nu1);
    }
}
