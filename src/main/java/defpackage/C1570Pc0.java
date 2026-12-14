package defpackage;

import java.io.File;

/* JADX INFO: renamed from: Pc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1570Pc0 extends AbstractC1466Oc0 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ C1882Sc0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1570Pc0(C1882Sc0 c1882Sc0, File file) {
        super(file);
        this.f = c1882Sc0;
    }

    @Override // defpackage.AbstractC1986Tc0
    public final File a() {
        int i;
        boolean z = this.e;
        C1882Sc0 c1882Sc0 = this.f;
        File file = this.a;
        if (!z && this.c == null) {
            InterfaceC0139Bi0 interfaceC0139Bi0 = c1882Sc0.R.c;
            if (interfaceC0139Bi0 != null && !((Boolean) interfaceC0139Bi0.k(file)).booleanValue()) {
                return null;
            }
            File[] fileArrListFiles = file.listFiles();
            this.c = fileArrListFiles;
            if (fileArrListFiles == null) {
                InterfaceC0555Fi0 interfaceC0555Fi0 = c1882Sc0.R.e;
                if (interfaceC0555Fi0 != null) {
                    interfaceC0555Fi0.j(file, new H0(file));
                }
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr != null && (i = this.d) < fileArr.length) {
            this.d = i + 1;
            return fileArr[i];
        }
        if (!this.b) {
            this.b = true;
            return file;
        }
        InterfaceC0139Bi0 interfaceC0139Bi1 = c1882Sc0.R.d;
        if (interfaceC0139Bi1 != null) {
            interfaceC0139Bi1.k(file);
        }
        return null;
    }
}
