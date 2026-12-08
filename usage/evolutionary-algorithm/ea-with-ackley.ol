
import "definitions" from 'de.evoal.core.math';

import "definitions" from 'de.evoal.optimisation.core';
import "definitions" from 'de.evoal.pipeline.base';
import "definitions" from 'de.evoal.pipeline.benchmarks';
import "definitions" from 'de.evoal.pipeline.optimisation';

import "definitions" from 'de.evoal.optimisation.core';
import "definitions" from 'de.evoal.optimisation.ea.optimisation';

import "data" from 'ackley-data';

module 'ea-with-ackley' {
	specify problem 'ackley' {
		search for data 'x:0', data 'x:1'
		
		map with 'benchmark-function' {
			'benchmarks' := [
				'benchmark-configuration' { function := ackley {}; reads := [data 'x:0', data 'x:1']; writes := [data 'y:0']; }
			];
		}
		
		and minimise data 'y:0'
	}
	
	configure 'evolutionary-algorithm' for 'ackley' {
		'number-of-generations' := 1000;

	    'size-of-population' := 100;
		'maximum-age' := 100;

		'initialisation' := 'random-population' {};
	
	    'comparator' := 'weighted-sum' {
	    	weights := [1.0];
	    };

		genotype := [
			'double-chromosome' {
				genes:= [
					gene {content:= data 'x:0';}
				];
			},
			'double-chromosome' {
				genes:= [
					gene {content:= data 'x:1';}
				];
			}		
		];
	
		handlers := [];
		
		selectors := selectors {
			offspring := 'elite-selector' {
				'size-factor' := 0.3;
				'non-elite-selector' := 'tournament-selector' {
					'size-factor' := 0.1;
				};				
			};
			survivor := 'elite-selector' {
				'size-factor' := 0.3;
				'non-elite-selector' := 'tournament-selector' {
					'size-factor' := 0.1;
				};	
			};
		};
		
		alterers := alterers {
			crossover := [
				'correlation-line-crossover' {
					position := 0.3; 
					probability := 0.6;
					
				}
			];
			mutator := [
				'correlation-gaussian-mutator' {
					probability := 0.8;
					threshold:= 0.7;
				}
			];
		};

	    document := [ 'best-candidate-per-iteration' {} ];
	}
}