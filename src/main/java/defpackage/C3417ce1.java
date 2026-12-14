package defpackage;

import java.io.File;
import java.util.Locale;

/* JADX INFO: renamed from: ce1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3417ce1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C3685de1 X;
    public final /* synthetic */ byte[] Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3417ce1(String str, String str2, C3685de1 c3685de1, byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = str;
        this.W = str2;
        this.X = c3685de1;
        this.Y = bArr;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3417ce1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C3417ce1 c3417ce1 = new C3417ce1(this.V, this.W, this.X, this.Y, interfaceC4174fU);
        c3417ce1.U = obj;
        return c3417ce1;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0129  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x0138  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        String str;
        Object nu1;
        AbstractC2402Xc0 abstractC2402Xc0;
        Object c2303Wd1;
        XU xu = XU.O;
        int i2 = this.T;
        String str2 = "application/pdf";
        String str3 = this.W;
        if (i2 != 0) {
            if (i2 == 1) {
                i = this.S;
                String str4 = (String) this.U;
                Gg3.i(obj);
                str = str4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            abstractC2402Xc0 = (AbstractC2402Xc0) obj;
            if (abstractC2402Xc0 instanceof C2298Wc0) {
                c2303Wd1 = new C2407Xd1(((C2298Wc0) abstractC2402Xc0).a);
            } else {
                if (abstractC2402Xc0 instanceof C2194Vc0) {
                    throw new C6288nN();
                }
                c2303Wd1 = new C2303Wd1(((C2194Vc0) abstractC2402Xc0).a);
            }
            return c2303Wd1;
        }
        Gg3.i(obj);
        String lowerCase = AbstractC5868ln2.j0(this.V, '.', "").toLowerCase(Locale.ROOT);
        i = (AbstractC2894ag3.b(str3, "application/pdf") || lowerCase.equals("pdf")) ? 1 : 0;
        boolean z = AbstractC8011tn2.u(str3, "image/", false) || C3685de1.c.contains(lowerCase);
        C3685de1 c3685de1 = this.X;
        if (i == 0 && !z) {
            boolean zContains = C3685de1.d.contains(lowerCase);
            byte[] bArr = this.Y;
            if (!zContains) {
                return new C2407Xd1(new String(bArr, SD.a));
            }
            File file = new File(c3685de1.a.getCacheDir(), "memory_doc_read.".concat(lowerCase));
            try {
                AbstractC3946ed0.p(file, bArr);
                nu1 = T00.e(file);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            String str5 = (String) (nu1 instanceof NU1 ? null : nu1);
            file.delete();
            return str5 != null ? new C2407Xd1(str5) : new C2303Wd1("could not read the file");
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("memoryDocTranscribe", new C5911ly1[0]);
        if (strC == null) {
            return new C2303Wd1("no transcribe prompt on this phone");
        }
        S72 s72D = S72.g.d(c3685de1.a);
        this.U = strC;
        this.S = i;
        this.T = 1;
        Object objD = AbstractC7301r83.d(s72D.f, this);
        if (objD == xu) {
            return xu;
        }
        str = strC;
        obj = objD;
        String str6 = ((C4205fb1) obj).a;
        if (i == 0) {
            str2 = AbstractC8011tn2.o(str3) ? "image/jpeg" : str3;
        }
        String str7 = str2;
        C3679dd0 c3679dd0 = new C3679dd0(str6);
        this.U = null;
        this.T = 2;
        obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2876ad0(c3679dd0, str7, this.Y, str, null), this);
        if (obj == xu) {
            return xu;
        }
        abstractC2402Xc0 = (AbstractC2402Xc0) obj;
        if (abstractC2402Xc0 instanceof C2298Wc0) {
            c2303Wd1 = new C2407Xd1(((C2298Wc0) abstractC2402Xc0).a);
        } else {
            if (abstractC2402Xc0 instanceof C2194Vc0) {
                throw new C6288nN();
            }
            c2303Wd1 = new C2303Wd1(((C2194Vc0) abstractC2402Xc0).a);
        }
        return c2303Wd1;
    }
}
