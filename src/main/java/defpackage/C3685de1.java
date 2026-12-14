package defpackage;

import android.content.Context;
import java.util.Set;

/* JADX INFO: renamed from: de1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3685de1 {
    public static final Set c = B52.i("jpg", "jpeg", "png", "webp", "heic", "heif");
    public static final Set d = B52.i("docx", "xlsx", "pptx");
    public static volatile C5911ly1 e;
    public final Context a;
    public final C2203Ve1 b;

    public C3685de1(Context context) {
        this.a = context;
        this.b = C2203Ve1.o.e(context);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object a(String str, String str2, byte[] bArr, String str3, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        C2615Zd1 c2615Zd1;
        byte[] bArr2;
        String str4;
        InterfaceC0659Gi0 interfaceC0659Gi1;
        String str5;
        String str6;
        C3685de1 c3685de1;
        if (interfaceC4174fU instanceof C2615Zd1) {
            c2615Zd1 = (C2615Zd1) interfaceC4174fU;
            int i = c2615Zd1.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2615Zd1.Z = i - Integer.MIN_VALUE;
            } else {
                c2615Zd1 = new C2615Zd1(this, interfaceC4174fU);
            }
        } else {
            c2615Zd1 = new C2615Zd1(this, interfaceC4174fU);
        }
        C2615Zd1 c2615Zd2 = c2615Zd1;
        Object objH = c2615Zd2.X;
        XU xu = XU.O;
        int i2 = c2615Zd2.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                InterfaceC0659Gi0 interfaceC0659Gi2 = c2615Zd2.W;
                String str7 = c2615Zd2.V;
                byte[] bArr3 = c2615Zd2.U;
                String str8 = c2615Zd2.T;
                String str9 = c2615Zd2.S;
                c3685de1 = c2615Zd2.R;
                Gg3.i(objH);
                interfaceC0659Gi1 = interfaceC0659Gi2;
                str5 = str7;
                bArr2 = bArr3;
                str4 = str8;
                str6 = str9;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        c2615Zd2.R = this;
        c2615Zd2.S = str;
        c2615Zd2.T = str2;
        bArr2 = bArr;
        c2615Zd2.U = bArr2;
        c2615Zd2.V = str3;
        c2615Zd2.W = interfaceC0659Gi0;
        c2615Zd2.Z = 1;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3417ce1(str, str2, this, bArr, null), c2615Zd2);
        if (objH == xu) {
            return xu;
        }
        str4 = str2;
        interfaceC0659Gi1 = interfaceC0659Gi0;
        str5 = str3;
        str6 = str;
        c3685de1 = this;
        AbstractC2511Yd1 abstractC2511Yd1 = (AbstractC2511Yd1) objH;
        if (!(abstractC2511Yd1 instanceof C2407Xd1)) {
            if (abstractC2511Yd1 instanceof C2303Wd1) {
                return new C0020Ae1(((C2303Wd1) abstractC2511Yd1).a);
            }
            throw new C6288nN();
        }
        C2203Ve1 c2203Ve1 = c3685de1.b;
        String str10 = ((C2407Xd1) abstractC2511Yd1).a;
        c2615Zd2.R = null;
        c2615Zd2.S = null;
        c2615Zd2.T = null;
        c2615Zd2.U = null;
        c2615Zd2.V = null;
        c2615Zd2.W = null;
        c2615Zd2.Z = 2;
        c2203Ve1.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0540Fe1(str10, c2203Ve1, bArr2, str6, str5, interfaceC0659Gi1, str4, null), c2615Zd2);
        return objH == xu ? xu : objH;
    }
}
