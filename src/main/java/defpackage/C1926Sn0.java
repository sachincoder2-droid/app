package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: Sn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1926Sn0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public boolean T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1926Sn0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1926Sn0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1926Sn0(interfaceC4174fU, this.V, this.W);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:8:0x0023, B:58:0x0162, B:59:0x017a, B:61:0x0185, B:62:0x0186, B:64:0x01b2, B:68:0x0208, B:66:0x01df, B:67:0x01f4, B:72:0x020f, B:15:0x003a, B:54:0x0135, B:18:0x0047, B:35:0x00c1, B:36:0x00ca, B:38:0x00d0, B:42:0x00e1, B:44:0x00e6, B:46:0x00f2, B:49:0x00f9, B:50:0x0100, B:51:0x0101, B:73:0x0210, B:74:0x0215, B:21:0x0050, B:23:0x0058, B:25:0x0080, B:30:0x0097, B:32:0x00a4, B:60:0x017b), top: B:117:0x0015, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01df A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:8:0x0023, B:58:0x0162, B:59:0x017a, B:61:0x0185, B:62:0x0186, B:64:0x01b2, B:68:0x0208, B:66:0x01df, B:67:0x01f4, B:72:0x020f, B:15:0x003a, B:54:0x0135, B:18:0x0047, B:35:0x00c1, B:36:0x00ca, B:38:0x00d0, B:42:0x00e1, B:44:0x00e6, B:46:0x00f2, B:49:0x00f9, B:50:0x0100, B:51:0x0101, B:73:0x0210, B:74:0x0215, B:21:0x0050, B:23:0x0058, B:25:0x0080, B:30:0x0097, B:32:0x00a4, B:60:0x017b), top: B:117:0x0015, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01f4 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:8:0x0023, B:58:0x0162, B:59:0x017a, B:61:0x0185, B:62:0x0186, B:64:0x01b2, B:68:0x0208, B:66:0x01df, B:67:0x01f4, B:72:0x020f, B:15:0x003a, B:54:0x0135, B:18:0x0047, B:35:0x00c1, B:36:0x00ca, B:38:0x00d0, B:42:0x00e1, B:44:0x00e6, B:46:0x00f2, B:49:0x00f9, B:50:0x0100, B:51:0x0101, B:73:0x0210, B:74:0x0215, B:21:0x0050, B:23:0x0058, B:25:0x0080, B:30:0x0097, B:32:0x00a4, B:60:0x017b), top: B:117:0x0015, inners: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x01b2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01df, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01f4, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strE;
        C2342Wn0 c2342Wn0;
        Object objH;
        Object next;
        C1199Ln0 c1199Ln0;
        Object objB;
        boolean zBooleanValue;
        Object objB2;
        boolean z;
        boolean zBooleanValue2;
        String str;
        XU xu = XU.O;
        int i = this.U;
        UG2 ug2 = UG2.a;
        Context context = this.V;
        String str2 = this.W;
        try {
            if (i != 0) {
                if (i == 1) {
                    c2342Wn0 = (C2342Wn0) this.S;
                    Gg3.i(obj);
                    objH = obj;
                } else if (i == 2) {
                    C1199Ln0 c1199Ln1 = (C1199Ln0) this.S;
                    Gg3.i(obj);
                    c1199Ln0 = c1199Ln1;
                    objB = obj;
                    zBooleanValue = ((Boolean) objB).booleanValue();
                    C2238Vn0 c2238Vn0 = C2238Vn0.a;
                    String str3 = c1199Ln0.d;
                    File file = new File(C2238Vn0.l(context, str2), "cohort.bin");
                    long j = c1199Ln0.f;
                    String str4 = c1199Ln0.h;
                    C3169bi0 c3169bi0 = C3169bi0.n0;
                    this.S = c1199Ln0;
                    this.T = zBooleanValue;
                    this.U = 3;
                    objB2 = C2238Vn0.b(str3, file, j, str4, c3169bi0, this);
                    if (objB2 == xu) {
                        return xu;
                    }
                    z = zBooleanValue;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = this.T;
                    C1199Ln0 c1199Ln2 = (C1199Ln0) this.S;
                    Gg3.i(obj);
                    c1199Ln0 = c1199Ln2;
                    objB2 = obj;
                }
                zBooleanValue2 = ((Boolean) objB2).booleanValue();
                C2238Vn0 c2238Vn1 = C2238Vn0.a;
                AbstractC3946ed0.q(C2238Vn0.m(context, str2), c1199Ln0.g);
                C0561Fj2.g.f(str2);
                synchronized (LZ1.d) {
                    LZ1.f.remove(str2);
                    LZ1.g.remove(str2);
                }
                C2238Vn0.c(str2, new C1510On0(new File(C2238Vn0.l(context, str2), "cohort.bin").length() + new File(C2238Vn0.l(context, str2), "model.tflite").length(), false));
                File file2 = AbstractC3806e6.a;
                if (z) {
                    str = "GUARDIAN model " + str2 + " downloaded " + ((int) (((c1199Ln0.e + c1199Ln0.f) + 524288) / 1048576)) + " MB";
                } else if (zBooleanValue2) {
                    str = "GUARDIAN model " + str2 + " put back: the model file was already on the phone, only its cohort was fetched";
                } else {
                    str = "GUARDIAN model " + str2 + " put back from the files already on the phone, nothing fetched";
                }
                AbstractC3806e6.c(str);
                return ug2;
            }
            Gg3.i(obj);
            C2238Vn0 c2238Vn2 = C2238Vn0.a;
            if (C2238Vn0.k(context, str2)) {
                C2238Vn0.c(str2, new C1510On0(new File(C2238Vn0.l(context, str2), "cohort.bin").length() + new File(C2238Vn0.l(context, str2), "model.tflite").length(), false));
                return ug2;
            }
            Long l = new Long(C2238Vn0.d(context, str2));
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                C2238Vn0.c(str2, new C1510On0(l.longValue(), true));
                return ug2;
            }
            C2238Vn0.c(str2, new C1302Mn0(-1));
            c2342Wn0 = C2342Wn0.a;
            this.S = c2342Wn0;
            this.U = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C2134Un0(context, null), this);
            if (objH == xu) {
                return xu;
            }
            c2342Wn0.getClass();
            Iterator it = ((List) objH).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C1199Ln0) next).a, str2));
            C1199Ln0 c1199Ln3 = (C1199Ln0) next;
            if (c1199Ln3 == null) {
                throw new IOException("not-on-server");
            }
            C2238Vn0 c2238Vn3 = C2238Vn0.a;
            File fileL = C2238Vn0.l(context, str2);
            if (!fileL.isDirectory() && !fileL.mkdirs()) {
                throw new IOException("mkdir");
            }
            C2238Vn0.m(context, str2).delete();
            String str5 = c1199Ln3.c;
            File file3 = new File(C2238Vn0.l(context, str2), "model.tflite");
            long j2 = c1199Ln3.e;
            String str6 = c1199Ln3.g;
            R8 r8 = new R8(str2, 13);
            this.S = c1199Ln3;
            this.U = 2;
            c1199Ln0 = c1199Ln3;
            objB = C2238Vn0.b(str5, file3, j2, str6, r8, this);
            if (objB == xu) {
                return xu;
            }
            zBooleanValue = ((Boolean) objB).booleanValue();
            C2238Vn0 c2238Vn4 = C2238Vn0.a;
            String str7 = c1199Ln0.d;
            File file4 = new File(C2238Vn0.l(context, str2), "cohort.bin");
            long j3 = c1199Ln0.f;
            String str8 = c1199Ln0.h;
            C3169bi0 c3169bi1 = C3169bi0.n0;
            this.S = c1199Ln0;
            this.T = zBooleanValue;
            this.U = 3;
            objB2 = C2238Vn0.b(str7, file4, j3, str8, c3169bi1, this);
            if (objB2 == xu) {
                return xu;
            }
            z = zBooleanValue;
            zBooleanValue2 = ((Boolean) objB2).booleanValue();
            C2238Vn0 c2238Vn5 = C2238Vn0.a;
            AbstractC3946ed0.q(C2238Vn0.m(context, str2), c1199Ln0.g);
            C0561Fj2.g.f(str2);
            synchronized (LZ1.d) {
                LZ1.f.remove(str2);
                LZ1.g.remove(str2);
                C2238Vn0.c(str2, new C1510On0(new File(C2238Vn0.l(context, str2), "cohort.bin").length() + new File(C2238Vn0.l(context, str2), "model.tflite").length(), false));
                File file5 = AbstractC3806e6.a;
                if (z) {
                    str = "GUARDIAN model " + str2 + " downloaded " + ((int) (((c1199Ln0.e + c1199Ln0.f) + 524288) / 1048576)) + " MB";
                } else if (zBooleanValue2) {
                    str = "GUARDIAN model " + str2 + " put back: the model file was already on the phone, only its cohort was fetched";
                } else {
                    str = "GUARDIAN model " + str2 + " put back from the files already on the phone, nothing fetched";
                }
                AbstractC3806e6.c(str);
                return ug2;
            }
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                C2238Vn0.a(context, str2);
                C2238Vn0.c(str2, C1614Pn0.a);
                File file6 = AbstractC3806e6.a;
                AbstractC0094Ax.v("GUARDIAN model ", str2, " download cancelled");
                throw th;
            }
            C2238Vn0.a(context, str2);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            if ((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof SocketTimeoutException) || (th instanceof SSLException)) {
                strE = "No internet — try again on Wi-Fi.";
            } else if (message.equals("not-on-server")) {
                strE = "This model is not on the server yet.";
            } else if (message.equals("checksum") || AbstractC8011tn2.u(message, "size ", false)) {
                strE = "The download was corrupted — tap Retry.";
            } else if (AbstractC5868ln2.x(message, "ENOSPC", true) || AbstractC5868ln2.x(message, "No space", true)) {
                strE = "Not enough storage on the phone.";
            } else {
                strE = AbstractC8011tn2.u(message, "HTTP ", false) ? AbstractC6079mb1.e("The server answered ", message, " — try again later.") : AbstractC6079mb1.e("Download failed (", th.getClass().getSimpleName(), ") — tap Retry.");
            }
            C2238Vn0.c(str2, new C1406Nn0(strE));
            File file7 = AbstractC3806e6.a;
            String simpleName = th.getClass().getSimpleName();
            String message2 = th.getMessage();
            AbstractC0094Ax.y(AbstractC0094Ax.n("GUARDIAN model ", str2, " download FAILED: ", simpleName, " "), message2 != null ? AbstractC5868ln2.p0(80, message2) : null);
        }
    }
}
