package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: yK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9223yK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ HK T;
    public final /* synthetic */ C3064bK U;
    public final /* synthetic */ Uri V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9223yK(HK hk, C3064bK c3064bK, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = hk;
        this.U = c3064bK;
        this.V = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9223yK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9223yK c9223yK = new C9223yK(this.T, this.U, this.V, interfaceC4174fU);
        c9223yK.S = obj;
        return c9223yK;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x004b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        Object nu1;
        Boolean bool;
        boolean z;
        Object obj2;
        AW2 aw2A;
        String strJ0;
        String strE;
        Uri uri;
        Context context;
        Uri uriCreateDocument;
        OutputStream outputStreamOpenOutputStream;
        boolean z2;
        int i = 18;
        int i2 = 1;
        boolean z3 = false;
        Gg3.i(obj);
        HK hk = this.T;
        C4410gM c4410gM = hk.b;
        C3064bK c3064bK = this.U;
        List<String> listH = C4410gM.h(c4410gM, c3064bK.a);
        if (listH.isEmpty()) {
            return new C5472kK("", 0, false);
        }
        Uri uri2 = this.V;
        Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri2, DocumentsContract.getTreeDocumentId(uri2));
        Context context2 = hk.a;
        AW2 aw2 = new AW2(context2, uriBuildDocumentUriUsingTree, z3, i);
        String str = c3064bK.a;
        AW2 aw2A2 = HK.a(hk, aw2, str);
        if (aw2A2 == null) {
            return new C5472kK("", 0, false);
        }
        int i3 = 0;
        for (String str2 : listH) {
            File file = new File(hk.b.d(str), str2);
            if (file.isFile()) {
                try {
                    String strN0 = AbstractC5868ln2.n0(str2, '/', "");
                    try {
                        if (((AbstractC8011tn2.o(strN0) ? 1 : 0) ^ i2) != 0) {
                            char[] cArr = new char[i2];
                            cArr[0] = '/';
                            Iterator it = AbstractC5868ln2.d0(strN0, cArr, 0, 6).iterator();
                            aw2A = aw2A2;
                            while (true) {
                                if (it.hasNext()) {
                                    aw2A = HK.a(hk, aw2A, (String) it.next());
                                    if (aw2A == null) {
                                    }
                                }
                                z2 = false;
                                nu1 = Boolean.valueOf(z2);
                                bool = Boolean.FALSE;
                                z = nu1 instanceof NU1;
                                obj2 = nu1;
                                if (z) {
                                    obj2 = bool;
                                }
                                i2 = 1;
                                i2 = 1;
                                if (((Boolean) obj2).booleanValue()) {
                                    i3++;
                                }
                            }
                        } else {
                            aw2A = aw2A2;
                        }
                        uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), uri, strE, strJ0);
                    } catch (Exception unused) {
                        uriCreateDocument = null;
                    }
                    strJ0 = AbstractC5868ln2.j0(str2, '/', str2);
                    AW2 aw2G = aw2A.g(strJ0);
                    if (aw2G != null) {
                        try {
                            DocumentsContract.deleteDocument(((Context) aw2G.P).getContentResolver(), (Uri) aw2G.Q);
                        } catch (Exception unused2) {
                        }
                    }
                    strE = HK.e(str2);
                    uri = (Uri) aw2A.Q;
                    context = (Context) aw2A.P;
                    AW2 aw3 = uriCreateDocument != null ? new AW2(context, uriCreateDocument, z3, i) : null;
                    if (aw3 == null || (outputStreamOpenOutputStream = context2.getContentResolver().openOutputStream((Uri) aw3.Q)) == null) {
                        z2 = false;
                    } else {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                AbstractC9048xf3.e(fileInputStream, outputStreamOpenOutputStream);
                                AbstractC8254uh3.a(fileInputStream, null);
                                AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                                z2 = true;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC8254uh3.a(outputStreamOpenOutputStream, th3);
                                throw th4;
                            }
                        }
                    }
                    nu1 = Boolean.valueOf(z2);
                } catch (Throwable th5) {
                    nu1 = new NU1(th5);
                }
                bool = Boolean.FALSE;
                z = nu1 instanceof NU1;
                obj2 = nu1;
                if (z) {
                    obj2 = bool;
                }
                i2 = 1;
                i2 = 1;
                if (((Boolean) obj2).booleanValue()) {
                    i3++;
                }
            }
        }
        boolean z4 = i2;
        if (i3 <= 0) {
            z4 = 0;
        }
        return new C5472kK(NK.g(Ch3.b(context2), "/", str), i3, z4);
    }
}
