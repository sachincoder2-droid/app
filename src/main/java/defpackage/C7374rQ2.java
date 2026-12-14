package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: rQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7374rQ2 {
    public static final C7374rQ2 a = new C7374rQ2();
    public static volatile C7642sQ2 b;

    public static Interpreter a(Context context, String str, Interpreter.Options options) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            byte[] bArrG = AbstractC9048xf3.g(inputStreamOpen);
            AbstractC8254uh3.a(inputStreamOpen, null);
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrG.length).order(ByteOrder.nativeOrder());
            byteBufferOrder.put(bArrG);
            byteBufferOrder.rewind();
            return new Interpreter(byteBufferOrder, options);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8254uh3.a(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    public static C5911ly1 c(Context context, Interpreter.Options options) {
        Object nu1;
        Interpreter interpreterA;
        try {
            String[] list = context.getAssets().list("wakeword");
            nu1 = Boolean.valueOf(list != null && AbstractC0450Ei.k(list, "stage2_v7.tflite"));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            return new C5911ly1(null, "missing");
        }
        try {
            interpreterA = a(context, "wakeword/stage2_v7.tflite", options);
            try {
                int[] iArrShape = interpreterA.getInputTensor(0).shape();
                int[] iArrShape2 = interpreterA.getOutputTensor(0).shape();
                DataType dataType = DataType.FLOAT32;
                if (Arrays.equals(iArrShape, new int[]{1, 32, 96}) && Arrays.equals(iArrShape2, new int[]{1, 4}) && interpreterA.getInputTensor(0).dataType() == dataType && interpreterA.getOutputTensor(0).dataType() == dataType) {
                    float[][] fArr = {new float[4]};
                    float[][] fArr2 = new float[32][];
                    for (int i = 0; i < 32; i++) {
                        fArr2[i] = new float[96];
                    }
                    interpreterA.run(new float[][][]{fArr2}, fArr);
                    C0565Fk2 c0565Fk2 = C0565Fk2.d;
                    if (!Float.isNaN(AbstractC2735a53.c(fArr[0]))) {
                        return new C5911ly1(interpreterA, null);
                    }
                    interpreterA.close();
                    return new C5911ly1(null, "nan");
                }
                interpreterA.close();
                return new C5911ly1(null, "shape");
            } catch (Throwable th2) {
                th = th2;
                if (interpreterA != null) {
                    try {
                        interpreterA.close();
                    } catch (Throwable unused) {
                    }
                }
                return new C5911ly1(null, "load_".concat(th.getClass().getSimpleName()));
            }
        } catch (Throwable th3) {
            th = th3;
            interpreterA = null;
        }
    }

    public final synchronized C7642sQ2 b(Context context) {
        try {
            C7642sQ2 c7642sQ2 = b;
            if (c7642sQ2 != null) {
                return c7642sQ2;
            }
            Interpreter.Options optionsD = C2215Vh1.a.d(1);
            String[] list = context.getAssets().list("wakeword");
            boolean z = list != null && AbstractC0450Ei.k(list, "hello_maya.tflite");
            C5911ly1 c5911ly1C = c(context, optionsD);
            try {
                Interpreter interpreterA = a(context, "wakeword/melspectrogram.tflite", optionsD);
                C7642sQ2 c7642sQ3 = new C7642sQ2(interpreterA, a(context, "wakeword/embedding_model.tflite", optionsD), a(context, "wakeword/hey_maya.tflite", optionsD), a(context, "wakeword/wake_up_maya.tflite", optionsD), z ? a(context, "wakeword/hello_maya.tflite", optionsD) : null, (Interpreter) c5911ly1C.O, (String) c5911ly1C.P);
                interpreterA.resizeInput(0, new int[]{1, 1760});
                interpreterA.allocateTensors();
                try {
                    AbstractC3806e6.c("WAKE models=v7");
                } catch (Throwable unused) {
                }
                String str = c7642sQ3.g;
                if (str != null) {
                    try {
                        File file = AbstractC3806e6.a;
                        C0565Fk2 c0565Fk2 = C0565Fk2.d;
                        AbstractC3806e6.c("WAKE stage2 off why=".concat(str));
                    } catch (Throwable unused2) {
                    }
                }
                b = c7642sQ3;
                return c7642sQ3;
            } catch (Throwable th) {
                Interpreter interpreter = (Interpreter) c5911ly1C.O;
                if (interpreter != null) {
                    try {
                        interpreter.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
