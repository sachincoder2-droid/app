package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: Ly0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1242Ly0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Bitmap S;
    public GN1 T;
    public Context U;
    public Bitmap V;
    public String W;
    public String X;
    public int Y;
    public final /* synthetic */ byte[] Z;
    public final /* synthetic */ C5646kz0 a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ JSONObject c0;
    public final /* synthetic */ FN1 d0;
    public final /* synthetic */ C2296Wb2 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1242Ly0(byte[] bArr, C5646kz0 c5646kz0, String str, JSONObject jSONObject, FN1 fn1, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Z = bArr;
        this.a0 = c5646kz0;
        this.b0 = str;
        this.c0 = jSONObject;
        this.d0 = fn1;
        this.e0 = c2296Wb2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1242Ly0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1242Ly0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Bitmap bitmapDecodeByteArray;
        GN1 gn1;
        Context context;
        Object objN;
        Bitmap bitmap;
        String str;
        String str2;
        byte[] byteArray;
        XU xu = XU.O;
        int i = this.Y;
        String str3 = this.b0;
        C5646kz0 c5646kz0 = this.a0;
        if (i == 0) {
            Gg3.i(obj);
            byte[] bArr = this.Z;
            if (bArr != null) {
                try {
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                } catch (Throwable unused) {
                    bitmapDecodeByteArray = null;
                }
            } else {
                bitmapDecodeByteArray = null;
            }
            gn1 = GN1.a;
            context = c5646kz0.a;
            JSONObject jSONObject = this.c0;
            String strJ = AbstractC0094Ax.j("author", jSONObject);
            C7191qj1 c7191qj1 = C7191qj1.d0;
            String strOptString = jSONObject.optString("handle");
            this.S = bitmapDecodeByteArray;
            this.T = gn1;
            this.U = context;
            this.V = bitmapDecodeByteArray;
            this.W = str3;
            this.X = strJ;
            this.Y = 1;
            objN = c7191qj1.N(this, c5646kz0.a, strOptString);
            if (objN == xu) {
                return xu;
            }
            bitmap = bitmapDecodeByteArray;
            str = strJ;
            str2 = str3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = this.X;
            String str5 = this.W;
            Bitmap bitmap2 = this.V;
            context = this.U;
            gn1 = this.T;
            Bitmap bitmap3 = this.S;
            Gg3.i(obj);
            str = str4;
            str2 = str5;
            bitmapDecodeByteArray = bitmap3;
            bitmap = bitmap2;
            objN = obj;
        }
        Bitmap bitmapA = GN1.a(gn1, context, bitmap, str2, str, (String) objN, this.d0, this.e0, 0.0f, 128);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmapA.getWidth() * bitmapA.getHeight()) / 4);
            try {
                bitmapA.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                AbstractC8254uh3.a(byteArrayOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable unused2) {
            byteArray = null;
        }
        bitmapA.recycle();
        if (bitmapDecodeByteArray != null) {
            bitmapDecodeByteArray.recycle();
        }
        if (byteArray == null) {
            return null;
        }
        Context context2 = c5646kz0.a;
        String strConcat = "quote_".concat(AbstractC5868ln2.p0(24, str3));
        String strP0 = AbstractC5868ln2.p0(200, str3);
        C2296Wb2 c2296Wb2 = this.e0;
        return C7191qj1.O(context2, strConcat, byteArray, new C7246qx0(c2296Wb2.c, c2296Wb2.d, strP0, c2296Wb2.b, "poster"));
    }
}
