package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final class H30 {
    public static final ByteBuffer a(int i) {
        return ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder());
    }

    public static final int b(int i, String str) {
        String str2;
        Integer numJ;
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("(\\d+)$").matcher(str), 0, str);
        return (c6869pY0A == null || (str2 = (String) ((C6333nY0) c6869pY0A.a()).get(1)) == null || (numJ = AbstractC7743sn2.j(10, str2)) == null) ? i : numJ.intValue();
    }

    public static final int c(Interpreter interpreter, int i) {
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i2 = 0; i2 < outputTensorCount; i2++) {
            int[] iArrShape = interpreter.getOutputTensor(i2).shape();
            if (iArrShape.length == 3 && iArrShape[2] == i) {
                return i2;
            }
        }
        throw new IllegalStateException(("no output of length " + i).toString());
    }

    public static final I30 d(Interpreter interpreter, int i) {
        if (interpreter.getInputTensorCount() != 3) {
            throw new IllegalArgumentException(AbstractC6494o8.j("expected 3 inputs, got ", interpreter.getInputTensorCount()).toString());
        }
        ArrayList arrayList = new ArrayList();
        int i2 = -1;
        for (int i3 = 0; i3 < 3; i3++) {
            int[] iArrShape = interpreter.getInputTensor(i3).shape();
            if (iArrShape.length == 4) {
                i2 = i3;
            } else if (iArrShape.length == 3 && iArrShape[2] == i) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        if (i2 < 0 || arrayList.size() != 2) {
            throw new IllegalArgumentException("unexpected input shapes".toString());
        }
        List listK0 = AbstractC6552oM.k0(arrayList, new G30(interpreter, 0));
        int iIntValue = ((Number) listK0.get(0)).intValue();
        int iIntValue2 = ((Number) listK0.get(1)).intValue();
        I30 i30 = new I30();
        i30.a = iIntValue;
        i30.b = iIntValue2;
        i30.c = i2;
        return i30;
    }

    public static final void e(ByteBuffer byteBuffer, float[] fArr) {
        byteBuffer.rewind();
        byteBuffer.asFloatBuffer().put(fArr);
        byteBuffer.rewind();
    }

    public static final int f(Interpreter interpreter) {
        int outputTensorCount = interpreter.getOutputTensorCount();
        for (int i = 0; i < outputTensorCount; i++) {
            if (interpreter.getOutputTensor(i).shape().length == 4) {
                return i;
            }
        }
        throw new IllegalStateException("no state output".toString());
    }

    public static MappedByteBuffer g(Context context, String str) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                AbstractC8254uh3.a(fileInputStream, null);
                AbstractC8254uh3.a(assetFileDescriptorOpenFd, null);
                return map;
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
                AbstractC8254uh3.a(assetFileDescriptorOpenFd, th3);
                throw th4;
            }
        }
    }

    public static J30 h(Context context) throws IOException {
        MappedByteBuffer mappedByteBufferG = g(context, "dtln/dtln_aec_128_1.tflite");
        C2215Vh1 c2215Vh1 = C2215Vh1.a;
        Interpreter interpreter = new Interpreter(mappedByteBufferG, c2215Vh1.d(1));
        try {
            Interpreter interpreter2 = new Interpreter(g(context, "dtln/dtln_aec_128_2.tflite"), c2215Vh1.d(1));
            try {
                return new J30(interpreter, interpreter2);
            } catch (Throwable th) {
                interpreter.close();
                interpreter2.close();
                throw th;
            }
        } catch (Throwable th2) {
            interpreter.close();
            throw th2;
        }
    }
}
