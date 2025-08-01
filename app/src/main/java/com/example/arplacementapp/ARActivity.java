package com.example.arplacementapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.ar.core.Anchor;
import com.google.ar.core.TrackingState;
import com.google.ar.sceneform.AnchorNode;
import com.google.ar.sceneform.math.Vector3;
import com.google.ar.sceneform.rendering.Color;
import com.google.ar.sceneform.rendering.MaterialFactory;
import com.google.ar.sceneform.rendering.ModelRenderable;
import com.google.ar.sceneform.rendering.ShapeFactory;
import com.google.ar.sceneform.ux.ArFragment;
import com.google.ar.sceneform.ux.TransformableNode;

public class ARActivity extends AppCompatActivity {

    private ArFragment arFragment;
    private TextView tvTip;
    private Button btnBack;

    private boolean objectPlaced = false;
    private String selectedDrill = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aractivity);

        arFragment = (ArFragment) getSupportFragmentManager().findFragmentById(R.id.arFragment);
        tvTip = findViewById(R.id.tvTip);
        btnBack = findViewById(R.id.btnBack);

        selectedDrill = getIntent().getStringExtra("selected_drill");

        // Back button exits AR
        btnBack.setOnClickListener(v -> finish());

        // Show/hide tip text based on tracking
        arFragment.getArSceneView().getScene().addOnUpdateListener(frameTime -> {
            if (arFragment.getArSceneView().getArFrame() != null) {
                TrackingState state = arFragment.getArSceneView().getArFrame().getCamera().getTrackingState();
                runOnUiThread(() -> {
                    if (state == TrackingState.TRACKING) {
                        tvTip.setVisibility(View.GONE);
                    } else {
                        tvTip.setVisibility(View.VISIBLE);
                    }
                });
            }
        });

        // Tap to place selected drill
        arFragment.setOnTapArPlaneListener((hitResult, plane, motionEvent) -> {
            if (objectPlaced) return;

            Anchor anchor = hitResult.createAnchor();

            if ("DRILL_1".equals(selectedDrill)) {
                placeCube(anchor, android.graphics.Color.RED);
            } else if ("DRILL_2".equals(selectedDrill)) {
                placeCube(anchor, android.graphics.Color.YELLOW);
            } else if ("DRILL_3".equals(selectedDrill)) {
                placeCylinder(anchor, android.graphics.Color.GREEN);
            }

            objectPlaced = true;
        });
    }

    private void placeCube(Anchor anchor, int color) {
        MaterialFactory.makeOpaqueWithColor(this, new Color(color))
                .thenAccept(material -> {
                    ModelRenderable model = ShapeFactory.makeCube(
                            new Vector3(0.1f, 0.1f, 0.1f),
                            new Vector3(0f, 0.05f, 0f),
                            material);
                    addNode(anchor, model);
                });
    }

    private void placeCylinder(Anchor anchor, int color) {
        MaterialFactory.makeOpaqueWithColor(this, new Color(color))
                .thenAccept(material -> {
                    ModelRenderable model = ShapeFactory.makeCylinder(
                            0.05f, // radius
                            0.15f, // height
                            new Vector3(0f, 0.075f, 0f),
                            material);
                    addNode(anchor, model);
                });
    }
    private void addNode(Anchor anchor, ModelRenderable model) {
        AnchorNode anchorNode = new AnchorNode(anchor);
        anchorNode.setParent(arFragment.getArSceneView().getScene());

        TransformableNode node = new TransformableNode(arFragment.getTransformationSystem());
        node.setParent(anchorNode);
        node.setRenderable(model);
        node.select();
    }
}
