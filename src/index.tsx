import React, { Component } from 'react'
import {
  requireNativeComponent,
  UIManager,
  Platform,
  type ViewStyle,
  NativeModules,
} from 'react-native';
import PropTypes from 'prop-types'

const LINKING_ERROR =
  `The package 'face-recognition-sdk' doesn't seem to be linked. Make sure: \n\n` +
  Platform.select({ ios: "- You have run 'pod install'\n", default: '' }) +
  '- You rebuilt the app after installing the package\n' +
  '- You are not using Expo Go\n';

type FaceRecognitionSdkProps = {
  color: string;
  style: ViewStyle;
  cameraLens: number;
  livenessLevel: number;
};

const ComponentName = 'FaceRecognitionSdkView';

export const FaceRecognitionSdkView =
  UIManager.getViewManagerConfig(ComponentName) != null
    ? requireNativeComponent<FaceRecognitionSdkProps>(ComponentName)
    : () => {
        throw new Error(LINKING_ERROR);
      };
      
/** One registered person (e.g. employee ID) and that person's Base64 face templates. */
export type FaceGalleryPerson = {
  id: string | number;
  templates: string | string[];
};

export type FaceGalleryInfo = {
  persons: number;
  templates: number;
};

export type FindDuplicateFacesOptions = {
  /** Minimum similarity for a template to count as the same face. Default 0.8. */
  threshold?: number;
  /** IDs to skip, e.g. the employee whose face is being re-registered. */
  excludeIds?: Array<string | number>;
  /** Maximum number of matches to return. 0 (default) returns all. */
  maxResults?: number;
};

export type DuplicateFaceMatch = {
  id: string;
  /** Best similarity among this person's templates. */
  score: number;
  /** Number of this person's templates that reached the threshold. */
  matchedTemplates: number;
  totalTemplates: number;
};

export const {FaceSDKModule} = NativeModules;
