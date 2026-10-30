package com.stardima.ui.tools;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
public class DynamicIslandView extends FrameLayout {
    private GLSurfaceView glSurfaceView;
    private DynamicIslandRenderer renderer;

    public DynamicIslandView(Context context) {
        super(context);
        init(context);
    }

    public DynamicIslandView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        GLSurfaceView gLSurfaceView = new GLSurfaceView(context);
        this.glSurfaceView = gLSurfaceView;
        gLSurfaceView.setEGLContextClientVersion(2);
        DynamicIslandRenderer dynamicIslandRenderer = new DynamicIslandRenderer();
        this.renderer = dynamicIslandRenderer;
        this.glSurfaceView.setRenderer(dynamicIslandRenderer);
        this.glSurfaceView.setRenderMode(1);
        addView(this.glSurfaceView, new FrameLayout.LayoutParams(-1, -1));
    }

    public void setBaseHue(float hue) {
        this.renderer.setBaseHue(hue);
    }

    public void setIntensity(float intensity) {
        this.renderer.setIntensity(intensity);
    }

    public void onResume() {
        this.glSurfaceView.onResume();
    }

    public void onPause() {
        this.glSurfaceView.onPause();
    }

    private static class DynamicIslandRenderer implements GLSurfaceView.Renderer {
        private float baseHue;
        private final String fragmentShaderCode;
        private float intensity;
        private int positionHandle;
        private int program;
        private long startTime;
        private int uHueLoc;
        private int uIntensityLoc;
        private int uResolutionLoc;
        private int uTimeLoc;
        private FloatBuffer vertexBuffer;
        private final String vertexShaderCode;
        private final float[] vertices;

        private DynamicIslandRenderer() {
            this.baseHue = 200.0f;
            this.intensity = 1.0f;
            this.vertices = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
            this.vertexShaderCode = "attribute vec4 aPosition;void main(){gl_Position = aPosition;}";
            this.fragmentShaderCode = "precision mediump float;uniform vec2 uResolution;uniform float uTime;uniform float uHue;uniform float uIntensity;vec3 hsv2rgb(vec3 c){vec3 rgb = clamp(abs(mod(c.x*6.0+vec3(0.0,4.0,2.0),6.0)-3.0)-1.0,0.0,1.0);rgb = rgb*rgb*(3.0-2.0*rgb);return c.z * mix(vec3(1.0), rgb, c.y);}float pillSDF(vec2 p, vec2 size, float radius) {vec2 d = abs(p)-size+vec2(radius);return length(max(d,0.0))-radius;}void main(){vec2 uv = gl_FragCoord.xy / uResolution.xy;vec2 aspect = vec2(uResolution.x/uResolution.y,1.0);vec2 p = (uv-0.5)*aspect*2.0;p.y += sin(uTime*0.6)*0.02;vec2 pillSize=vec2(0.9,0.12);float radius=0.06;float d=pillSDF(p,pillSize,radius);float glow=exp(-d*40.0)+exp(-d*18.0)*0.8+exp(-d*8.0)*0.5+exp(-d*3.5)*0.25;float pulse=0.5+0.5*sin(uTime*2.0);float hue=mod(uHue+sin(uTime*0.9)*10.0+pulse*8.0,360.0)/360.0;vec3 baseColor=hsv2rgb(vec3(hue,1.0,1.0));float inside=1.0-smoothstep(-0.002,0.006,d);vec3 fill=baseColor*inside*(0.7+0.3*pulse)*uIntensity;float rim=smoothstep(0.0,-0.02,d)*(0.4+0.6*pulse);vec3 rimColor=hsv2rgb(vec3(mod(hue+0.06,1.0),0.9,1.0))*rim*0.6*uIntensity;vec3 color=fill+rimColor+baseColor*glow*0.9*uIntensity;float dist=length(p);float vignette=smoothstep(1.6,0.6,dist);vec3 background=vec3(0.02,0.02,0.03)*vignette;vec3 finalColor=1.0-exp(-(color+background));finalColor=pow(finalColor,vec3(0.95));gl_FragColor=vec4(finalColor,1.0);}";
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl, EGLConfig config) {
            this.startTime = System.currentTimeMillis();
            int iLoadShader = loadShader(35633, "attribute vec4 aPosition;void main(){gl_Position = aPosition;}");
            int iLoadShader2 = loadShader(35632, "precision mediump float;uniform vec2 uResolution;uniform float uTime;uniform float uHue;uniform float uIntensity;vec3 hsv2rgb(vec3 c){vec3 rgb = clamp(abs(mod(c.x*6.0+vec3(0.0,4.0,2.0),6.0)-3.0)-1.0,0.0,1.0);rgb = rgb*rgb*(3.0-2.0*rgb);return c.z * mix(vec3(1.0), rgb, c.y);}float pillSDF(vec2 p, vec2 size, float radius) {vec2 d = abs(p)-size+vec2(radius);return length(max(d,0.0))-radius;}void main(){vec2 uv = gl_FragCoord.xy / uResolution.xy;vec2 aspect = vec2(uResolution.x/uResolution.y,1.0);vec2 p = (uv-0.5)*aspect*2.0;p.y += sin(uTime*0.6)*0.02;vec2 pillSize=vec2(0.9,0.12);float radius=0.06;float d=pillSDF(p,pillSize,radius);float glow=exp(-d*40.0)+exp(-d*18.0)*0.8+exp(-d*8.0)*0.5+exp(-d*3.5)*0.25;float pulse=0.5+0.5*sin(uTime*2.0);float hue=mod(uHue+sin(uTime*0.9)*10.0+pulse*8.0,360.0)/360.0;vec3 baseColor=hsv2rgb(vec3(hue,1.0,1.0));float inside=1.0-smoothstep(-0.002,0.006,d);vec3 fill=baseColor*inside*(0.7+0.3*pulse)*uIntensity;float rim=smoothstep(0.0,-0.02,d)*(0.4+0.6*pulse);vec3 rimColor=hsv2rgb(vec3(mod(hue+0.06,1.0),0.9,1.0))*rim*0.6*uIntensity;vec3 color=fill+rimColor+baseColor*glow*0.9*uIntensity;float dist=length(p);float vignette=smoothstep(1.6,0.6,dist);vec3 background=vec3(0.02,0.02,0.03)*vignette;vec3 finalColor=1.0-exp(-(color+background));finalColor=pow(finalColor,vec3(0.95));gl_FragColor=vec4(finalColor,1.0);}");
            int iGlCreateProgram = GLES20.glCreateProgram();
            this.program = iGlCreateProgram;
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            GLES20.glAttachShader(this.program, iLoadShader2);
            GLES20.glLinkProgram(this.program);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.vertices.length * 4);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
            this.vertexBuffer = floatBufferAsFloatBuffer;
            floatBufferAsFloatBuffer.put(this.vertices);
            this.vertexBuffer.position(0);
            this.positionHandle = GLES20.glGetAttribLocation(this.program, "aPosition");
            this.uTimeLoc = GLES20.glGetUniformLocation(this.program, "uTime");
            this.uResolutionLoc = GLES20.glGetUniformLocation(this.program, "uResolution");
            this.uHueLoc = GLES20.glGetUniformLocation(this.program, "uHue");
            this.uIntensityLoc = GLES20.glGetUniformLocation(this.program, "uIntensity");
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl, int width, int height) {
            GLES20.glViewport(0, 0, width, height);
            GLES20.glUseProgram(this.program);
            GLES20.glUniform2f(this.uResolutionLoc, width, height);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl) {
            GLES20.glClear(16384);
            GLES20.glUseProgram(this.program);
            GLES20.glUniform1f(this.uTimeLoc, (System.currentTimeMillis() - this.startTime) / 1000.0f);
            GLES20.glUniform1f(this.uHueLoc, this.baseHue);
            GLES20.glUniform1f(this.uIntensityLoc, this.intensity);
            GLES20.glEnableVertexAttribArray(this.positionHandle);
            GLES20.glVertexAttribPointer(this.positionHandle, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.positionHandle);
        }

        private int loadShader(int type, String shaderCode) {
            int iGlCreateShader = GLES20.glCreateShader(type);
            GLES20.glShaderSource(iGlCreateShader, shaderCode);
            GLES20.glCompileShader(iGlCreateShader);
            return iGlCreateShader;
        }

        public void setBaseHue(float hue) {
            this.baseHue = hue;
        }

        public void setIntensity(float intensity) {
            this.intensity = Math.max(0.0f, Math.min(1.0f, intensity));
        }
    }
}
