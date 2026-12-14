package defpackage;

import java.io.File;

/* JADX INFO: renamed from: Rc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1778Rc0 extends AbstractC1466Oc0 {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ C1882Sc0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1778Rc0(C1882Sc0 c1882Sc0, File file) {
        super(file);
        this.e = c1882Sc0;
    }

    @Override // defpackage.AbstractC1986Tc0
    public final File a() {
        InterfaceC0555Fi0 interfaceC0555Fi0;
        boolean z = this.b;
        C1882Sc0 c1882Sc0 = this.e;
        File file = this.a;
        if (!z) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = c1882Sc0.R.c;
            if (interfaceC0139Bi0 != null && !((Boolean) interfaceC0139Bi0.k(file)).booleanValue()) {
                return null;
            }
            this.b = true;
            return file;
        }
        File[] fileArr = this.c;
        if (fileArr != null && this.d >= fileArr.length) {
            InterfaceC0139Bi0 interfaceC0139Bi1 = c1882Sc0.R.d;
            if (interfaceC0139Bi1 != null) {
                interfaceC0139Bi1.k(file);
            }
            return null;
        }
        if (fileArr == null) {
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null && (interfaceC0555Fi0 = c1882Sc0.R.e) != null) {
                interfaceC0555Fi0.j(file, new H0(file));
            }
            File[] fileArr2 = this.c;
            if (fileArr2 == null || fileArr2.length == 0) {
                InterfaceC0139Bi0 interfaceC0139Bi2 = c1882Sc0.R.d;
                if (interfaceC0139Bi2 != null) {
                    interfaceC0139Bi2.k(file);
                }
                return null;
            }
        }
        File[] fileArr3 = this.c;
        int i = this.d;
        this.d = i + 1;
        return fileArr3[i];
    }
}
